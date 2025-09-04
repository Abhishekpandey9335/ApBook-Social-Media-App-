package com.example.apBook.post;
import com.example.blog.model.Post;
import com.example.blog.repository.PostRepository;
import com.example.blog.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class controller {
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostController(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Post> getAll() {
        return postRepository.findAll();
    }

    @PostMapping("/{userId}")
    public Post create(@PathVariable Long userId, @RequestBody Post post) {
        return userRepository.findById(userId).map(user -> {
            post.setAuthor(user);
            return postRepository.save(post);
        }).orElseThrow(() -> new RuntimeException("User not found"));
    }

}
