package com.olamiredev.digicoreevents.listener.event;

import com.olamiredev.digicoreevents.data.event.BookingCreatedEvent;
import com.olamiredev.digicoreevents.data.exception.NotFoundException;
import com.olamiredev.digicoreevents.data.exception.OverBookedException;
import com.olamiredev.digicoreevents.repository.EventsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import static com.olamiredev.digicoreevents.data.discrete.EventStatus.CLOSED;

@Component
@Slf4j
@RequiredArgsConstructor
public class BookingCreatedEventListener implements ApplicationListener<BookingCreatedEvent> {

    private final EventsRepository eventsRepository;

    @Transactional(isolation = Isolation.READ_UNCOMMITTED, propagation = Propagation.REQUIRES_NEW, noRollbackFor = OverBookedException.class)
    @Override
    public void onApplicationEvent(BookingCreatedEvent event) {
        var targetEvent = eventsRepository.findById(event.getEventId()).orElseThrow(() -> new NotFoundException("Event not found"));
        if(targetEvent.getBookedSeats().size() >= targetEvent.getTotalSeats()){
            targetEvent.setStatus(CLOSED);
            log.info("Event {} set to => {}", targetEvent.getId(), eventsRepository.save(targetEvent).getStatus());
            if(targetEvent.getBookedSeats().size() > targetEvent.getTotalSeats()){
                log.warn("Booked seats exceeds total seat, resolving..");
                var excess = targetEvent.getBookedSeats().subList(targetEvent.getTotalSeats() - 1, targetEvent.getBookedSeats().size() - 1);
                if(excess.parallelStream().anyMatch(booking -> booking.getId().equals(event.getBookingId()))) {
                    log.warn("Danger! Will Robinson!! Event {} is overbooked", event.getEventId());
                    throw new OverBookedException("Event %d is overbook");
                }
            }
        }
    }
}
