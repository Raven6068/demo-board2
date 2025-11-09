package com.example.demo.service;

import com.example.demo.model.CommentEntity;
import com.example.demo.repository.CommentJpaRepository;
import com.example.demo.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    // JdbcTemplate Repository 주입 (과제 요구사항 만족을 위함)
    @Autowired
    @Qualifier("jdbcCommentRepository") // CommentRepository.java에 지정했던 이름 사용
    private CommentRepository jdbcRepository;

    // JPA Repository 주입 (과제 요구사항 만족 및 실제 API 구현을 위함)
    @Autowired
    private CommentJpaRepository jpaRepository;

    // --- API 구현은 JPA를 사용합니다. ---

    /**
     * 댓글 저장 (JPA 사용)
     */
    public CommentEntity save(CommentEntity comment) {
        // JPA의 save 메서드는 CommentEntity를 받아 DB에 저장하고, 저장된 Entity를 반환합니다.
        return jpaRepository.save(comment);
    }

    /**
     * 특정 게시글의 댓글 전체 조회 (JPA 사용)
     * JPA의 findByPostId 네이밍 룰을 이용합니다.
     */
    public List<CommentEntity> findCommentsByPostId(Long postId) {
        return jpaRepository.findByPostId(postId);
    }

    /**
     * 댓글 ID로 조회 (JPA 사용)
     */
    public CommentEntity findById(Long id) {
        return jpaRepository.findById(id).orElse(null);
    }

    /**
     * 댓글 삭제 (JPA 사용)
     */
    public void delete(Long id) {
        jpaRepository.deleteById(id);
    }
}