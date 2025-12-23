
package com.tcs.mappingjpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tcs.mappingjpa.entity.Post;
import com.tcs.mappingjpa.entity.Tags;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
}