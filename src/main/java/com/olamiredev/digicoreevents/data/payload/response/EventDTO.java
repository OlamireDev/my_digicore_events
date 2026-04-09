package com.olamiredev.digicoreevents.data.payload.response;

import com.olamiredev.digicoreevents.data.discrete.EventStatus;
import com.olamiredev.digicoreevents.data.model.Event;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class EventDTO {

    private Long id;

    private String title;

    private String description;

    private LocalDate date;

    private String venue;

    private long totalSeats;

    private long bookedSeats;

    @Enumerated(value = EnumType.STRING)
    private EventStatus status;

    public static EventDTO fromEntity(Event event){
        return EventDTO.builder()
                .id(event.getId())
                .title(event.getTitle())
                .description(event.getDescription())
                .venue(event.getVenue())
                .totalSeats(event.getTotalSeats())
                .bookedSeats(event.getBookedSeats().size())
                .date(event.getDate())
                .status(event.getStatus())
                .build();
    }

}
