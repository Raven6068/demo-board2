package com.example.demo.service;

import com.example.demo.model.Post;
import com.example.demo.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    // 전체 게시글 조회
    public List<Post> findAll() {
        return postRepository.findAll();
    }

    // ID로 게시글 조회
    public Post findById(Long id) {
        Optional<Post> post = postRepository.findById(id);
        return post.orElse(null);
    }

    // 게시글 저장 (신규 or 수정)
    public void save(Post post) {
        postRepository.save(post);
    }

    // 게시글 삭제
    public void delete(Long id) {
        if (postRepository.existsById(id)) {
            postRepository.deleteById(id);
        }
    }
}
