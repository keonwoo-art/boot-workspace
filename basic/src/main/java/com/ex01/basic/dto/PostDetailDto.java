package com.ex01.basic.dto;

import com.ex01.basic.entity.PostEntity;
import lombok.*;
import org.springframework.beans.BeanUtils;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PostDetailDto {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updateTime;

    private String memberUsername;
    private Long postCount;

    public PostDetailDto(PostEntity postEntity){
        BeanUtils.copyProperties(postEntity, this);
        if (postEntity.getMemberEntity() != null) {
            this.memberUsername = postEntity.getMemberEntity().getUsername();
        }
    }
}