package com.grace.dto.request; 

public class EnhanceGraceDto {
    public String title; 
    public String description; 
    public String[] tags; 
    public String player; 

    public EnhanceGraceDto() {}

    public EnhanceGraceDto(String title, String description, String[] tags) {
        this.title = title; 
        this.description = description;
        this.tags = tags;
    }
}
