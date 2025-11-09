package com.example.demo.repository;

import com.example.demo.model.CommentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentJpaRepository extends JpaRepository<CommentEntity, Long> {
    // JPA 네이밍 룰을 사용하여 특정 게시글 ID로 댓글 목록을 조회하는 메서드를 정의
    List<CommentEntity> findByPostId(Long postId);
}