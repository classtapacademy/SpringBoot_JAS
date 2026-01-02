package com.tap.repository;

import org.springframework.data.repository.CrudRepository;

import com.tap.model.Book;

public interface BookRepository extends CrudRepository<Book, Integer> {
	
	public Book findById(int bid);

}
