package com.ex01.basic.controller;

import com.ex01.basic.dto.PostAllDto;
import com.ex01.basic.dto.PostDetailDto;
import com.ex01.basic.dto.PostDto;
import com.ex01.basic.service.PostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/post")
@Tag(name = "Post", description = "게시글 API")
public class PostController {

    private final PostService postService;

    @PostMapping
    @Operation(summary = "게시글 작성", security = @SecurityRequirement(name = "JWT"))
    public ResponseEntity<String> insert(
            @ParameterObject @ModelAttribute PostDto postDto, Authentication authentication) {
        String username = authentication.getName();
        postService.insert(postDto, username);
        return ResponseEntity.ok("게시글이 성공적으로 추가되었습니다.");
    }

    @GetMapping
    @Operation(summary = "게시글 목록 조회")
    public ResponseEntity<List<PostAllDto>> getPost() {
        return ResponseEntity.ok(postService.getPost());
    }

    @GetMapping("/{id}")
    @Operation(summary = "게시글 상세 조회", description = "로그인한 사용자가 조회 시 조회수가 카운트됩니다.")
    public ResponseEntity<PostDetailDto> getPostOne(
            @PathVariable("id") Long id, Authentication authentication) {
        String username = (authentication != null) ? authentication.getName() : null;

        return ResponseEntity.ok(postService.getPostOne(id, username));
    }
}
