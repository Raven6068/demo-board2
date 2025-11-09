package com.example.demo.repository;

import com.example.demo.model.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository("jdbcCommentRepository") // JPA 리포지토리와 구분하기 위해 이름 지정
public class CommentRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public CommentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // RowMapper 정의: ResultSet의 결과를 Comment 객체로 매핑하는 규칙
    private RowMapper<Comment> commentRowMapper = new RowMapper<Comment>() {
        @Override
        public Comment mapRow(ResultSet rs, int rowNum) throws SQLException {
            Comment comment = new Comment();
            comment.setId(rs.getLong("id"));
            comment.setPostId(rs.getLong("post_id"));
            comment.setContent(rs.getString("content"));
            comment.setAuthor(rs.getString("author"));
            return comment;
        }
    };

    /**
     * 특정 게시글 ID에 해당하는 모든 댓글을 조회합니다.
     */
    public List<Comment> findAllByPostId(Long postId) {
        // 테이블 이름은 'comments'라고 가정합니다.
        String sql = "SELECT id, post_id, content, author FROM comments WHERE post_id = ?";
        return jdbcTemplate.query(sql, commentRowMapper, postId);
    }

    // 참고: 과제 완성을 위해서는 save, findById, delete 등 CRUD 메서드 추가가 필요합니다.
}