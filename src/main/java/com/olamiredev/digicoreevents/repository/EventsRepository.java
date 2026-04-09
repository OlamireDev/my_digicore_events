package com.olamiredev.digicoreevents.repository;

import com.olamiredev.digicoreevents.data.discrete.EventStatus;
import com.olamiredev.digicoreevents.data.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface EventsRepository extends JpaRepository<Event, Long> {

    Optional<Event> findByIdAndDateAfterAndStatus(long id, LocalDate date, EventStatus status);

}
