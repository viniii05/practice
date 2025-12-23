
package com.tcs.mappingjpa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.tcs.mappingjpa.entity.Page;

@Repository
public interface PageRepository extends JpaRepository<Page, Long> {
    // Example: find pages by book ID
    List<Page> findByBookId(Long bookId);
}
