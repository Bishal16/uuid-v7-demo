package com.demo.uuiddemo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.generator.EventType;


import java.time.OffsetDateTime;
import java.util.UUID;
import org.hibernate.annotations.Generated;


@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
public class Event {
    @Id
    @Column(name = "id", updatable = false, nullable = false, columnDefinition = "uuid")
    private UUID id;

    @Generated(event = EventType.INSERT)
    @Column(name = "sequence", insertable = false, updatable = false, columnDefinition = "BIGSERIAL")
    private Long Sequence;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "location")
    private String location;

    @Column(name = "event_date", nullable = false)
    private OffsetDateTime eventDate;

}
