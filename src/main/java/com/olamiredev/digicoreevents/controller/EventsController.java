package com.olamiredev.digicoreevents.controller;

import com.olamiredev.digicoreevents.data.payload.request.CreateBookingRequestDTO;
import com.olamiredev.digicoreevents.data.payload.request.CreateEventRequestDTO;
import com.olamiredev.digicoreevents.data.payload.response.BookingDTO;
import com.olamiredev.digicoreevents.data.payload.response.EventDTO;
import com.olamiredev.digicoreevents.service.BookingsManagementService;
import com.olamiredev.digicoreevents.service.EventsManagementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/events")
public class EventsController {

    private final EventsManagementService eventsManagementService;

    private final BookingsManagementService bookingsManagementService;

    @PostMapping()
    public ResponseEntity<EventDTO> createEvent(@RequestBody @Valid CreateEventRequestDTO requestDTO) {
        return ResponseEntity.ok(eventsManagementService.createEvent(requestDTO));
    }

    @GetMapping
    public ResponseEntity<List<EventDTO>> getAllEvents() {
        return ResponseEntity.ok(eventsManagementService.getAllEvents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventDTO> getEvent(@PathVariable long id) {
        return ResponseEntity.ok(eventsManagementService.getEvent(id));
    }

    @PostMapping("/{id}/bookings")
    public ResponseEntity<BookingDTO> bookAnEventSeat(@RequestBody @Valid CreateBookingRequestDTO requestDTO,
                                                      @PathVariable long id) {
        return ResponseEntity.ok(bookingsManagementService.createEventBook(id, requestDTO));
    }

    @GetMapping("/{id}/bookings")
    public ResponseEntity<List<BookingDTO>> getBookedEventSeats(@PathVariable long id) {
        return ResponseEntity.ok(bookingsManagementService.getEventBookings(id));
    }

}
