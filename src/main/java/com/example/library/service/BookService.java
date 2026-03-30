package com.example.library.service;

import com.example.library.dto.BookRequestDTO;
import com.example.library.dto.BookResponseDTO;
import com.example.library.entity.Book;
import com.example.library.mapper.BookMapper;
import com.example.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    public BookResponseDTO findById(Long id){
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro nao encontrado"));
        return bookMapper.toResponseDTO(book);
    }

    public List<BookResponseDTO> findAll(){
        List<Book> books = bookRepository.findAll();
        return books.stream().map(bookMapper::toResponseDTO).toList();
    }

    public BookResponseDTO save(BookRequestDTO bookRequestDTO){
        Book book = bookMapper.toEntity(bookRequestDTO);
        Book saved = bookRepository.save(book);
        return bookMapper.toResponseDTO(saved);
    }

    public BookResponseDTO update(Long id, BookRequestDTO bookRequestDTO){
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro nao encontrado"));
        book.setPrice(bookRequestDTO.getPrice());
        book.setGenre(bookRequestDTO.getGenre());
        book.setTitle(bookRequestDTO.getTitle());
        book = bookRepository.save(book);
        return bookMapper.toResponseDTO(book);
    }

    public void delete(Long id){
        bookRepository.deleteById(id);
    }
}
