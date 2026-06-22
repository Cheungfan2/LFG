package com.lfg.lfg_backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    // 呼叫我們的 JPA 倉管員
    @Autowired
    private PostRepository repository;

    // 1. 讀取：從資料庫拿出所有招募文
    @GetMapping
    public List<Post> getAllPosts() {
        // 請倉管員去資料庫把所有文章找出來
        List<Post> allPosts = repository.findAll();
        
        // 將文章反轉，讓最新的文章排在最前面顯示
        Collections.reverse(allPosts); 
        return allPosts;
    }

    // 2. 寫入：把新文章存進資料庫
    @PostMapping
    public String createPost(@RequestBody Post newPost) {
        // 請倉管員把前端傳來的新文章，正式寫入資料庫
        repository.save(newPost);
        return "發布成功！";
    }
}