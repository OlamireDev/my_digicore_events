package com.olamiredev.digicoreevents.data.payload.response;

import com.olamiredev.digicoreevents.data.model.Booking;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.time.ZonedDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
@Slf4j
public class BookingDTO {

    private long id;

    private long eventId;

    private String attendeeName;

    private String attendeeEmail;

    private ZonedDateTime bookedAt;

    public static BookingDTO fromEntity(Booking booking){
        log.warn("converting booking {} to dto ", booking);
        var bookingDTO = BookingDTO.builder()
                .id(booking.getId())
                .eventId(booking.getEventId().getId())
                .attendeeName(booking.getAttendeeName())
                .attendeeEmail(booking.getAttendeeEmail())
                .bookedAt(booking.getBookedAt())
                .build();
        return bookingDTO;
    }

}
