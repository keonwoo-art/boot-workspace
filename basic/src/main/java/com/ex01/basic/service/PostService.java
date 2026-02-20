package com.ex01.basic.service;

import com.ex01.basic.dto.PostAllDto;
import com.ex01.basic.dto.PostDetailDto;
import com.ex01.basic.dto.PostDto;
import com.ex01.basic.entity.MemberEntity;
import com.ex01.basic.entity.PostCountEntity;
import com.ex01.basic.entity.PostEntity;
import com.ex01.basic.exception.MemberNotFoundException;
import com.ex01.basic.repository.MemRepository;
import com.ex01.basic.repository.PostCountRepository;
import com.ex01.basic.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final MemRepository memRepository;
    private final PostCountRepository postCountRepository;

    public void insert (PostDto postDto, String username) {
        MemberEntity memberEntity = memRepository.findByUsername(username)
                .orElseThrow(() -> new MemberNotFoundException("회원 가입 먼저 하세요."));

        PostEntity postEntity = new PostEntity();
        BeanUtils.copyProperties(postDto, postEntity);
        postEntity.setMemberEntity(memberEntity); // 작성자 설정

        postRepository.save(postEntity);
    }

    public List<PostAllDto> getPost() {
        return postRepository.findAll().stream()
                .map(PostAllDto::new)
                .toList();
    }

    public PostDetailDto getPostOne(Long id, String username) {
        PostEntity post = postRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException("존재하지 않는 게시글입니다."));

        if (username != null) {
            increaseView(post, username);
        }

        PostDetailDto dto = new PostDetailDto(post);
        dto.setPostCount(postCountRepository.countByPostEntity_Id(id));

        return dto;
    }

    private void increaseView(PostEntity post, String username) {
        MemberEntity member = memRepository.findByUsername(username)
                .orElseThrow(() -> new MemberNotFoundException("사용자 정보 없음"));

        if (!postCountRepository.existsByMemberEntity_IdAndPostEntity_Id(member.getId(), post.getId())) {
            PostCountEntity postCountEntity = new PostCountEntity(member, post);
            postCountRepository.save(postCountEntity);
        }
    }
}