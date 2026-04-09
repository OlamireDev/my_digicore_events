package com.olamiredev.digicoreevents.repository;

import com.olamiredev.digicoreevents.data.model.Booking;
import com.olamiredev.digicoreevents.data.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingsRepository extends JpaRepository<Booking, Long> {

    boolean existsByEventIdAndAttendeeEmail(Event eventId, String attendeeEmail);

}
