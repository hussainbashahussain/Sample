package com.bookstore.bookstore.service;

import com.bookstore.bookstore.model.Book;
import com.bookstore.bookstore.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<Book> findAllBooks()
    {
        return  bookRepository.findAll();
    }

    public  Book findBookById(Long id)
    {
        return  bookRepository.findById(id).orElse(null);
    }

    public  Book saveBook(Book book)
    {
        return  bookRepository.save(book);
    }

    public void deleteBook(Long id)
    {
         bookRepository.deleteById(id);
    }
}
