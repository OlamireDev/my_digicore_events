package com.olamiredev.digicoreevents.data.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.ZonedDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@ToString
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Event eventId;

    private String attendeeName;

    private String attendeeEmail;

    @CreationTimestamp
    private ZonedDateTime bookedAt;

    @UpdateTimestamp
    private ZonedDateTime updatedAt;
    
}
