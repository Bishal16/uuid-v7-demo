package com.demo.uuiddemo.DTO;

import lombok.Data;

@Data
public class CreateEventInput {
    private String title;
    private String description;
    private String location;
    private String eventDate;
}
