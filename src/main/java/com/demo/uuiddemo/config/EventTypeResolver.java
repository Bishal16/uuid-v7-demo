package com.demo.uuiddemo.config;

import com.demo.uuiddemo.entity.Event;
import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsData;
import graphql.schema.DataFetchingEnvironment;

@DgsComponent
public class EventTypeResolver {

    @DgsData(parentType = "Event", field = "id")
    public String id(DataFetchingEnvironment env) {
        Event event = env.getSource();
        return event.getId().toString();
    }
}
