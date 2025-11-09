package com.example.demo.model;

// JdbcTemplate을 위한 순수 Java 객체 (Entity 어노테이션 없음)
public class Comment {
    private Long id;
    private Long postId; // 어떤 게시글의 댓글인지 식별
    private String content;
    private String author; // 작성자명

    // Constructors
    public Comment() {}

    public Comment(Long id, Long postId, String content, String author) {
        this.id = id;
        this.postId = postId;
        this.content = content;
        this.author = author;
    }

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