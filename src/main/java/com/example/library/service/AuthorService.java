package com.example.library.service;

import com.example.library.controller.AuthorController;
import com.example.library.dto.AuthorRequestDTO;
import com.example.library.dto.AuthorResponseDTO;
import com.example.library.entity.Author;
import com.example.library.mapper.AuthorMapper;
import com.example.library.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    public AuthorService(AuthorRepository authorRepository, AuthorMapper authorMapper) {
        this.authorRepository = authorRepository;
        this.authorMapper = authorMapper;
    }

    public void delete(Long id){
        authorRepository.deleteById(id);
    }

    public AuthorResponseDTO save(AuthorRequestDTO authorRequestDTO){
        Author author = authorMapper.toEntity(authorRequestDTO);
        Author saved = authorRepository.save(author);
        return authorMapper.toResponseDTO(saved);
    }

    public List<AuthorResponseDTO> findAll(){
        List<Author> authors = authorRepository.findAll();
        return authors.stream().map(authorMapper::toResponseDTO).toList();
    }

    public AuthorResponseDTO findById(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente nao encontrado"));
        return authorMapper.toResponseDTO(author);
    }

    public AuthorResponseDTO update(Long id, AuthorRequestDTO authorRequestDTO) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente nao encontrado"));
            author.setName(authorRequestDTO.getName());
            author.setNationality(authorRequestDTO.getNationality());
            author = authorRepository.save(author);
            return authorMapper.toResponseDTO(author);
    }


}
