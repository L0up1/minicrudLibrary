package com.example.library.dto;

import org.springframework.stereotype.Component;

public class AuthorRequestDTO {

    private String name;
    private String nationality;

    public AuthorRequestDTO() {
    }

    public AuthorRequestDTO(String name, String nationality) {
        this.name = name;
        this.nationality = nationality;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }
}
