package com.ex01.basic.dto;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PostDto {
    private String title;
    private String content;
}
