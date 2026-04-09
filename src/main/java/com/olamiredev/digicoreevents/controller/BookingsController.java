package com.olamiredev.digicoreevents.controller;

import com.olamiredev.digicoreevents.service.BookingsManagementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/bookings")
public class BookingsController {

    private final BookingsManagementService bookingsManagementService;

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteBooking(@PathVariable long id) {
        return ResponseEntity.ok(bookingsManagementService.deleteBooking(id));
    }

}
