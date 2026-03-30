package com.example.library.controller;

import com.example.library.dto.AuthorRequestDTO;
import com.example.library.dto.AuthorResponseDTO;
import com.example.library.repository.AuthorRepository;
import com.example.library.service.AuthorService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/author")
public class AuthorController {
    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public List<AuthorResponseDTO> findAll(){
        return authorService.findAll();
    }

    @PostMapping
    public AuthorResponseDTO save(@RequestBody AuthorRequestDTO dto){
        return authorService.save(dto);
    }

    @GetMapping("/{id}")
    public AuthorResponseDTO findById(@PathVariable Long id){
        return authorService.findById(id);
    }

    @PutMapping("/{id}")
    public AuthorResponseDTO update(@RequestBody AuthorRequestDTO authorRequestDTO, @PathVariable Long id){
        return authorService.update(id, authorRequestDTO);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        authorService.delete(id);
    }
}
