package com.demo.uuiddemo.resolver;

import com.demo.uuiddemo.entity.Event;
import com.demo.uuiddemo.DTO.CreateEventInput;
import com.demo.uuiddemo.service.EventService;
import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsMutation;
import com.netflix.graphql.dgs.DgsQuery;
import com.netflix.graphql.dgs.InputArgument;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.UUID;

@Slf4j
@DgsComponent
@RequiredArgsConstructor
public class EventResolver {

    private final EventService eventService;


    @DgsQuery
    public List<Event> events() {
        return eventService.getAllEvents();
    }

    @DgsQuery
    public Event event(@InputArgument String id) {
        return eventService.getEventById(UUID.fromString(id))
                .orElse(null);
    }

    // Mutations
    @DgsMutation
    public Event createEvent(@InputArgument CreateEventInput input) {
        log.info("GraphQL mutation createEvent: title={}", input.getTitle());
        return eventService.createEvent(input);
    }
}
