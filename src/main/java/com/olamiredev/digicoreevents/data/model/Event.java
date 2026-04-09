package com.olamiredev.digicoreevents.data.model;

import com.olamiredev.digicoreevents.data.discrete.EventStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.List;

import static com.olamiredev.digicoreevents.data.discrete.EventStatus.OPEN;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Lob
    private String description;

    private LocalDate date;

    private String venue;

    private int totalSeats;

    @OneToMany(mappedBy = "eventId")
    private List<Booking> bookedSeats;

    @Builder.Default
    @Enumerated(value = EnumType.STRING)
    private EventStatus status = OPEN;

    @CreationTimestamp
    private ZonedDateTime createdAt;

    @UpdateTimestamp
    private ZonedDateTime updatedAt;
    
}
