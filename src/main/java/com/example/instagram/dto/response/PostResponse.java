package com.example.instagram.dto.response;


import com.example.instagram.entity.Post;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class PostResponse {

    private Long id;
    private String content;
    private LocalDateTime createdAt;
    private String imageUrl;

    private Long userId;
    private String username;
    private String profileImageUrl;

    private long commentCount;
    private long likeCount;
    private long bookmarkCount;

    // Entity => DTO 변환
    public static PostResponse from(Post post) {
        return PostResponse.builder()
                .id(post.getId())
                .content(post.getContent())
                .createdAt(post.getCreatedAt())
                .imageUrl(post.getImageUrl())
                .userId(post.getUser().getId())
                .username(post.getUser().getUsername())
                .profileImageUrl(post.getUser().getProfileImageUrl())
                .commentCount(0)
                .likeCount(0)
                .bookmarkCount(0)
                .build();
    }

    public static PostResponse from(Post post, long commentCount, long likeCount) {
        return from(post, commentCount, likeCount, 0);
    }

    public static PostResponse from(Post post, long commentCount, long likeCount, long bookmarkCount) {
        return PostResponse.builder()
                .id(post.getId())
                .content(post.getContent())
                .createdAt(post.getCreatedAt())
                .imageUrl(post.getImageUrl())
                .userId(post.getUser().getId())
                .username(post.getUser().getUsername())
                .profileImageUrl(post.getUser().getProfileImageUrl())
                .likeCount(likeCount)
                .commentCount(commentCount)
                .bookmarkCount(bookmarkCount)
                .build();
    }
}
