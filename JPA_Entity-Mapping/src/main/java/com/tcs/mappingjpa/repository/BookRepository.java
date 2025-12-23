
package com.tcs.mappingjpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.tcs.mappingjpa.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}