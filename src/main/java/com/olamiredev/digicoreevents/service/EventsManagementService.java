package com.olamiredev.digicoreevents.service;

import com.olamiredev.digicoreevents.data.exception.BadRequestException;
import com.olamiredev.digicoreevents.data.exception.NotFoundException;
import com.olamiredev.digicoreevents.data.model.Event;
import com.olamiredev.digicoreevents.data.payload.request.CreateEventRequestDTO;
import com.olamiredev.digicoreevents.data.payload.response.EventDTO;
import com.olamiredev.digicoreevents.repository.EventsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventsManagementService {

    private final EventsRepository eventsRepository;

    public EventDTO createEvent(CreateEventRequestDTO requestDTO){
        requestDTO.extraValidation();
        var event = Event.builder()
                .title(requestDTO.getTitle())
                .description(requestDTO.getDescription())
                .date(requestDTO.getDate())
                .venue(requestDTO.getVenue())
                .totalSeats(requestDTO.getTotalSeats())
                .bookedSeats(List.of())
                .build();
        event = eventsRepository.save(event);
        return EventDTO.fromEntity(event);
    }

    public List<EventDTO> getAllEvents(){
        return eventsRepository.findAll().parallelStream().map(EventDTO::fromEntity).toList();
    }

    public EventDTO getEvent(long eventId){
        if(eventId <= 0) throw new BadRequestException("invalid event id");
        return EventDTO.fromEntity(eventsRepository.findById(eventId)
                .orElseThrow(() -> new NotFoundException("Event not found")));
    }

}
