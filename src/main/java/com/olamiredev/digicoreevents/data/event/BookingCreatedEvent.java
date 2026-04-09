package com.olamiredev.digicoreevents.data.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class BookingCreatedEvent extends ApplicationEvent {

    private final long eventId;

    private final long bookingId;

    public BookingCreatedEvent(Object source, long eventId, long bookingId) {
        super(source);
        this.eventId = eventId;
        this.bookingId = bookingId;
    }

}
