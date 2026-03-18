package org.securinets.fst.user_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserStatsResponse {
    private Long userId;
    private String username;
    
    // Statistiques d'articles
    private Integer totalArticles;
    private Integer publishedArticles;
    private Integer draftArticles;
    private Long totalArticleViews;
    private Double averageViewsPerArticle;
    
    // Statistiques de profil
    private Long profileViews;
    
    // Activité récente
    private LocalDateTime lastArticleCreated;
    private LocalDateTime lastLogin;
    private LocalDateTime memberSince;
    
    // Article le plus populaire
    private PopularArticle mostViewedArticle;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PopularArticle {
        private Long id;
        private String title;
        private String category;
        private Long viewCount;
        private LocalDateTime createdAt;
    }
}
