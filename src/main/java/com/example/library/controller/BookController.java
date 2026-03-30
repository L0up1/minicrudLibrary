package com.example.library.controller;

import com.example.library.dto.BookRequestDTO;
import com.example.library.dto.BookResponseDTO;
import com.example.library.repository.BookRepository;
import com.example.library.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/{id}")
    public BookResponseDTO findById(@PathVariable Long id){
        return bookService.findById(id);
    }

    @GetMapping
    public List<BookResponseDTO> findAll(){
        return bookService.findAll();
    }

    @PostMapping
    public BookResponseDTO save(@RequestBody BookRequestDTO dto){
        return bookService.save(dto);
    }

    @DeleteMapping("/{id}")
    public void delete(Long id){
        bookService.delete(id);
    }

    @PutMapping("/{id}")
    public BookResponseDTO update(@PathVariable Long id, @RequestBody BookRequestDTO dto){
        return bookService.update(id, dto);
    }
}
