package com.example.library.mapper;

import com.example.library.dto.BookRequestDTO;
import com.example.library.dto.BookResponseDTO;
import com.example.library.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {
    public Book toEntity (BookRequestDTO bookRequestDTO){
        Book book = new Book();
        book.setGenre(bookRequestDTO.getGenre());
        book.setTitle(bookRequestDTO.getTitle());
        book.setPrice(bookRequestDTO.getPrice());
        return book;
    }

    public BookResponseDTO toResponseDTO(Book book){
        return new BookResponseDTO(
                book.getId(),
                book.getGenre(),
                book.getTitle(),
                book.getPrice()
        );
    }
}
