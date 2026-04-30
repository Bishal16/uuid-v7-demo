package com.demo.uuiddemo.repository;

import com.demo.uuiddemo.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface EventRepository extends JpaRepository<Event, UUID> {

    @Query("SELECT e FROM Event e ORDER BY e.id ASC")
    List<Event> findAllOrderedByUuidV7();

}
