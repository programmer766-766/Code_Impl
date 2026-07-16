package com.code.task.service;

import com.code.task.dtos.BlogRequestDto;
import com.code.task.entity.BlogEntity;
import com.code.task.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PreventXssService {

    @Autowired
    private BlogRepository blogRepository;

    public String addBlog(BlogRequestDto requestDto){

        BlogEntity blog=new BlogEntity();

        blog.setUsername(requestDto.getUsername());
        blog.setTitle(requestDto.getTitle());
        blog.setDescription(requestDto.getDescription());

        blogRepository.save(blog);

        return "Blog added";
    }

    public BlogEntity getBlogById(int blogId){
        return blogRepository.findById(blogId).get();
    }
}
