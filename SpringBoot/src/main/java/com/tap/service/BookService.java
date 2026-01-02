package com.tap.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tap.model.Book;
import com.tap.repository.BookRepository;

@Service
public class BookService {

	@Autowired
	private BookRepository br;

	public List<Book> getAllBooks() {
		return (List<Book>) br.findAll();

	}

	public Book getBook(int bid) {
		// TODO Auto-generated method stub
		return (Book) br.findById(bid);

	}

	public String insertBook(Book b) {
		Book b1 = br.save(b);
		if (b1 != null) {
			return "Book Inserted Successfully";
		}
		return "Book Not Inserted ";
	}

	public String updateBook(int bid, Book b) {

		if (br.findById(bid) != null) {
			br.save(b);
			return "Book Updated";
		} else {
			return "Book Not Updated";
		}

	}

	public String deleteBook(int bid) {
		if (br.findById(bid) != null) {
			br.deleteById(bid);
			return "Book Deleted";
		} else {

			return "Book not Deleted";
		}
	}

}
