package com.myjavalife.bookmanagement.repository;

import com.myjavalife.bookmanagement.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Integer> {
}
