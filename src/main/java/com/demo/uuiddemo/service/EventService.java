package com.demo.uuiddemo.service;

import com.demo.uuiddemo.entity.Event;
import com.demo.uuiddemo.repository.EventRepository;
import com.demo.uuiddemo.DTO.CreateEventInput;
import com.github.f4b6a3.uuid.UuidCreator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    @Transactional
    public Event createEvent(CreateEventInput input) {
        UUID uuidV7 = UuidCreator.getTimeOrderedEpoch();
        log.info("Creating event with UUID v7: {}", uuidV7);

        Event event = new Event();
        event.setId(uuidV7);
        event.setTitle(input.getTitle());
        event.setDescription(input.getDescription());
        event.setLocation(input.getLocation());
        event.setEventDate(LocalDateTime.parse(input.getEventDate(), DateTimeFormatter.ISO_LOCAL_DATE_TIME)
                        .atZone(ZoneId.of("Asia/Dhaka"))
                        .toOffsetDateTime());

//        event.setOrganizer(input.getOrganizer());

        Event saved = eventRepository.save(event);
        log.info("Saved event id={} title={}", saved.getId(), saved.getTitle());
        return saved;
    }

    @Transactional(readOnly = true)
    public List<Event> getAllEvents() {
        return eventRepository.findAllOrderedByUuidV7();
    }

    @Transactional(readOnly = true)
    public Optional<Event> getEventById(UUID id) {
        return eventRepository.findById(id);
    }

//    @Transactional(readOnly = true)
//    public List<Event> getEventsByOrganizer(String organizer) {
//        return eventRepository.findByOrganizerOrderedByUuidV7(organizer);
//    }
}
