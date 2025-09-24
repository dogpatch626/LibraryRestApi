package com.library.service.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Book {
    @JsonProperty("id")
    public int id;
    @JsonProperty("Title")
    public String Title;

    public Book(int id, String title) {
        this.id = id;
        Title = title;
    }
}