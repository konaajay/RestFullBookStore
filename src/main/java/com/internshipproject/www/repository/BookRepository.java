package com.internshipproject.www.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.internshipproject.www.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
}
