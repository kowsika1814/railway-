package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
    
    @GetMapping
    public String getAllComments(){
        return "comments";
    }

    @PostMapping
    public String createComment(){
        return "created";
    }

    @PutMapping("/{id}")
    public String updateComment(@PathVariable Long id){
        return "updated"+id;
    }
}
