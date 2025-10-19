package com.grace.entity; 

import jakarta.persistence.*; 
import java.time.LocalDate; 

@Entity 
@Table(name = "graces")
public class Grace {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id; 

    @Column 
    public String title; 

    @Column(nullable = false)
    public String link; 

    @Column 
    public String description; 
    
    @Column(columnDefinition = "text[]")
    public String[] tags; 

    @Column(nullable = false)
    public LocalDate created; 

    @Column(nullable = false)
    public LocalDate lastModified; 

    @Column(nullable = false)
    public String player; 

    public Grace() {}

}