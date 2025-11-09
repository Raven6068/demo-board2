package com.example.demo.controller;

import com.example.demo.model.CommentEntity;
import com.example.demo.model.User;
import com.example.demo.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@RestController // JSON/XML 데이터를 반환하는 Restful API 컨트롤러
@RequestMapping("/api")
public class CommentController {

    @Autowired
    private CommentService commentService;

    /**
     * GET /api/posts/{postId}/comments
     * 특정 게시글의 댓글 목록 조회 (Read)
     */
    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<List<CommentEntity>> getComments(@PathVariable Long postId) {
        List<CommentEntity> comments = commentService.findCommentsByPostId(postId);
        return ResponseEntity.ok(comments); // 200 OK와 댓글 목록 반환
    }

    /**
     * POST /api/comments
     * 댓글 생성 (Create) - CommentEntity 객체를 JSON으로 받아 처리
     */
    @PostMapping("/comments")
    public ResponseEntity<CommentEntity> createComment(@RequestBody CommentEntity comment, HttpSession session) {
        User user = (User) session.getAttribute("user");

        if (user == null) {
            // 로그인되어 있지 않으면 401 Unauthorized 반환 (비인증)
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        // 작성자 정보는 세션에서 가져온 사용자 이름으로 설정
        comment.setAuthor(user.getUsername());

        // 댓글 저장
        CommentEntity savedComment = commentService.save(comment);

        // 201 Created 응답과 저장된 댓글 객체 반환
        return ResponseEntity.status(HttpStatus.CREATED).body(savedComment);
    }

    /**
     * DELETE /api/comments/{id}
     * 댓글 삭제 (Delete) - 작성자 본인만 삭제 가능
     */
    @DeleteMapping("/comments/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        CommentEntity existingComment = commentService.findById(id);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build(); // 401 미인증
        }

        if (existingComment == null) {
            return ResponseEntity.notFound().build(); // 404 댓글 없음
        }

        // 작성자 확인
        if (!existingComment.getAuthor().equals(user.getUsername())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build(); // 403 권한 없음
        }

        commentService.delete(id);
        return ResponseEntity.noContent().build(); // 204 No Content (성공적으로 삭제됨)
    }
}