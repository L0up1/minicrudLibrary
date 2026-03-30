package com.example.library.mapper;

import com.example.library.dto.AuthorRequestDTO;
import com.example.library.dto.AuthorResponseDTO;
import com.example.library.entity.Author;
import org.springframework.stereotype.Component;

@Component
public class AuthorMapper {

    public Author toEntity(AuthorRequestDTO authorRequestDTO){
        Author author = new Author();
        author.setName(authorRequestDTO.getName());
        author.setNationality(authorRequestDTO.getNationality());
        return author;
    }

    public AuthorResponseDTO toResponseDTO(Author author) {
        return new AuthorResponseDTO(
                author.getId(),
                author.getName(),
                author.getNationality()
        );
    }
}
