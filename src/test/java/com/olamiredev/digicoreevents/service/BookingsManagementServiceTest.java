package com.olamiredev.digicoreevents.service;

import com.olamiredev.digicoreevents.data.exception.OverBookedException;
import com.olamiredev.digicoreevents.data.payload.request.CreateBookingRequestDTO;
import com.olamiredev.digicoreevents.data.payload.request.CreateEventRequestDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BookingsManagementServiceTest {

    @Autowired
    private BookingsManagementService bookingsManagementService;

    @Autowired
    private EventsManagementService eventsManagementService;

    @Test
    public void simulateBookOverLimitQuickly(){
        var multipleBookingsRequest = List.of(new CreateBookingRequestDTO("George Bush", "gb@gmail.com"),
                new CreateBookingRequestDTO("Pedro Pascal", "pp@gmail.com"));

        var event = eventsManagementService.createEvent(new CreateEventRequestDTO("Event 1", "Event description", LocalDate.now().plusDays(2),
                "Venue 1", 1));

        assertThrows(OverBookedException.class,
                () -> multipleBookingsRequest.parallelStream()
                        .forEach(request -> bookingsManagementService
                                .createEventBook(event.getId(), request)));

    }

}