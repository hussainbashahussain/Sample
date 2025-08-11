package com.bookstore.bookstore.service;

import com.bookstore.bookstore.model.Book;
import com.bookstore.bookstore.model.Order;
import com.bookstore.bookstore.repository.BookRepository;
import com.bookstore.bookstore.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private  OrderRepository orderRepository;

    @Autowired
    private BookRepository bookRepository;

    public  List<Order> findAllOrders() {
        return orderRepository.findAll();
    }

    public  Order findOrderById(Long id)
    {
        return  orderRepository.findById(id).orElse(null);
    }

    public  Order saveOrder(Order order)
    {
        // Fetch books from the database to ensure they are valid
        List<Book> validBooks = order.getBooks().stream()
                .map(book -> bookRepository.findById(book.getId())
                        .orElseThrow(() -> new IllegalArgumentException("Book with ID " + book.getId() + " not found")))
                .collect(Collectors.toList());

        // Set the validated books back into the order
        order.setBooks(validBooks);

        // Calculate the total price
        order.calculatedTotalPrice();


        // Save the order
        return orderRepository.save(order);
//        order.calculatedTotalPrice();
//        return orderRepository.save(order);
    }

    public  void deleteOrder(Long id)
    {
        orderRepository.deleteById(id);
    }

    public Book testFindBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book with ID " + id + " not found"));
    }

}
