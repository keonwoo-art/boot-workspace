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
public class PostAllDto {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private String memberUsername;

    public PostAllDto(PostEntity postEntity){
        BeanUtils.copyProperties(postEntity, this);
        if (postEntity.getMemberEntity() != null) {
            this.memberUsername = postEntity.getMemberEntity().getUsername();
        }
    }
}
