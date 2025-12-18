package com.example.instagram.service;

import com.example.instagram.dto.response.PostResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;

import java.util.List;

public interface BookmarkService {
    void toggleBookmark(Long postId, Long userId);
    boolean isBookmarked(Long postId, Long userId);
    long countByPostId(Long postId);
    Slice<PostResponse> getBookmarkedPosts(Long userId, Pageable pageable);
}
