package com.example.library.dto;

public class BookRequestDTO {
    private String genre;
    private String title;
    private double price;

    public BookRequestDTO() {
    }

    public BookRequestDTO(String genre, String title, double price) {
        this.genre = genre;
        this.title = title;
        this.price = price;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
