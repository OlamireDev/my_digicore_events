package com.olamiredev.digicoreevents.service;

import com.olamiredev.digicoreevents.data.event.BookingCreatedEvent;
import com.olamiredev.digicoreevents.data.exception.AlreadyExistsException;
import com.olamiredev.digicoreevents.data.exception.NotFoundException;
import com.olamiredev.digicoreevents.data.model.Booking;
import com.olamiredev.digicoreevents.data.payload.request.CreateBookingRequestDTO;
import com.olamiredev.digicoreevents.data.payload.response.BookingDTO;
import com.olamiredev.digicoreevents.repository.BookingsRepository;
import com.olamiredev.digicoreevents.repository.EventsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import static com.olamiredev.digicoreevents.data.discrete.EventStatus.CLOSED;
import static com.olamiredev.digicoreevents.data.discrete.EventStatus.OPEN;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingsManagementService {

    private final ApplicationEventPublisher eventPublisher;

    private final BookingsRepository bookingsRepository;

    private final EventsRepository eventsRepository;

    @Transactional
    public BookingDTO createEventBook(long eventId, CreateBookingRequestDTO requestDTO){
        var event = eventsRepository.findByIdAndDateAfterAndStatus(eventId, LocalDate.now(), OPEN)
                .orElseThrow(()-> new NotFoundException("Event not found"));

        if(bookingsRepository.existsByEventIdAndAttendeeEmail(event, requestDTO.getAttendeeEmail())) throw new AlreadyExistsException(String.format("Attendee %s has already booked", requestDTO.getAttendeeEmail()));

        var booking = Booking.builder()
                .eventId(event)
                .attendeeName(requestDTO.getAttendeeName())
                .attendeeEmail(requestDTO.getAttendeeEmail())
                .build();

        booking = bookingsRepository.save(booking);

        eventPublisher.publishEvent(new BookingCreatedEvent(this, eventId, booking.getId()));

        return BookingDTO.fromEntity(booking);
    }

    public boolean deleteBooking(long bookingId){
        var booking  = bookingsRepository.findById(bookingId)
                .orElseThrow(() -> new NotFoundException("Booking not found"));
        var event = booking.getEventId();
        bookingsRepository.delete(booking);
        if(event.getStatus().equals(CLOSED)){
            event.setStatus(OPEN);
            log.info("Event {} set to => {}", event.getId(), eventsRepository.save(event).getStatus());
        }
        return true;
    }

    public List<BookingDTO> getEventBookings(long eventId){
        var event  = eventsRepository.findById(eventId)
                .orElseThrow(() -> new NotFoundException("Event not found"));
        return event.getBookedSeats().parallelStream().map(BookingDTO::fromEntity).toList();
    }

}
