package com.grace.dto.request; 

import jakarta.validation.constraints.NotNull; 

public class CollectGraceDto {
    public String title; 
    @NotNull
    public String link; 
    public String description; 
    public String[] tags; 
    public String player; 

    public CollectGraceDto() {}

    public CollectGraceDto(String title, String link, String description, String[] tags, String player) {
        this.title = title; 
        this.link = link;
        this.description = description;
        this.tags = tags;
    }
}
