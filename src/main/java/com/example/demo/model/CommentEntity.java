package com.example.demo.model;

import javax.persistence.*;

@Entity
@Table(name = "comments") // JdbcTemplate과 동일한 테이블 사용
public class CommentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long postId; // 어떤 게시글의 댓글인지 식별

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private String author; // 작성자명

    // Constructors
    public CommentEntity() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPostId() { return postId; }
    public void setPostId(Long postId) { this.postId = postId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
}