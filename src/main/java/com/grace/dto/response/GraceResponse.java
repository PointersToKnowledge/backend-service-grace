package com.grace.dto.response;

import java.time.LocalDate; 

import jakarta.validation.constraints.NotNull; 

public class GraceResponse {
    public Long id; 
    public String title; 
    @NotNull
    public String link;
    public String description;
    public String[] tags;
    public LocalDate created; 
    public LocalDate lastModified; 
    public String player; 

    public GraceResponse() {}

    public GraceResponse(Long id, String title, String link, String description, String[] tags, LocalDate created, LocalDate lastModified, String player){
        this.id = id;
        this.title = title; 
        this.link = link; 
        this.description = description; 
        this.tags = tags; 
        this.created = created; 
        this.lastModified = lastModified; 
        this.player = player; 
    }
}
