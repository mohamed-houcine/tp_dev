package org.securinets.fst.user_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileResponse {
    private Long userId;
    private String username;
    private String displayName;  // NEW: Full name
    private String email;
    private String role;
    private Boolean isActive;
    private Boolean emailVerified;

    // Profile details
    private String avatarUrl;
    private String coverImageUrl;  // NEW: Cover photo
    private String bio;
    private String occupation;
    private String location;

    // Social links
    private String website;
    private String githubUrl;
    private String linkedinUrl;
    private String twitterUrl;

    // Statistics
    private Long totalArticleViews;
    private Integer totalArticlesPublished;
    private Long profileViews;

    // Dates
    private LocalDateTime memberSince;
    private LocalDateTime lastLogin;

    // Recent articles
    private List<ArticleSummary> recentArticles;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ArticleSummary {
        private Long id;
        private String title;
        private String coverImageUrl;
        private String category;
        private Long viewCount;
        private String status;
        private LocalDateTime createdAt;
    }
}