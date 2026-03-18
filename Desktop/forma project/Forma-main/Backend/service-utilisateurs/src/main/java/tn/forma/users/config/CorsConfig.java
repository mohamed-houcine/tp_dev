package org.securinets.fst.user_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

/**
 * Configuration CORS pour permettre les requêtes depuis le frontend Angular
 * 
 * IMPORTANT: Cette configuration doit être appliquée AVANT la configuration de sécurité
 * dans SecurityConfig.java via .cors(cors -> cors.configurationSource(corsConfigurationSource()))
 */
@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        
        // ====================================================================
        // ORIGINES AUTORISÉES
        // ====================================================================
        // Ajoutez ici toutes les URLs depuis lesquelles le frontend peut faire des requêtes
        configuration.setAllowedOrigins(Arrays.asList(
            "http://localhost:4200",        // Angular dev server
            "http://127.0.0.1:4200",        // Variante localhost
            "http://localhost:3000",        // React dev server (si nécessaire)
            "http://localhost:8081"         // Autre port si nécessaire
            // En production, ajoutez votre domaine :
            // "https://votre-domaine.com"
        ));
        
        // Alternative: autoriser toutes les origines (⚠️ À UTILISER SEULEMENT EN DEV)
        // configuration.setAllowedOriginPatterns(Arrays.asList("*"));
        
        // ====================================================================
        // MÉTHODES HTTP AUTORISÉES
        // ====================================================================
        configuration.setAllowedMethods(Arrays.asList(
            "GET",      // Lecture
            "POST",     // Création
            "PUT",      // Mise à jour complète
            "PATCH",    // Mise à jour partielle
            "DELETE",   // Suppression
            "OPTIONS",  // Preflight request (requis pour CORS)
            "HEAD"      // Métadonnées
        ));
        
        // ====================================================================
        // HEADERS AUTORISÉS
        // ====================================================================
        // Headers que le client peut envoyer
        configuration.setAllowedHeaders(Arrays.asList(
            "Authorization",       // Token JWT
            "Content-Type",        // Type de contenu (application/json)
            "Accept",              // Type de réponse accepté
            "Origin",              // Origine de la requête
            "X-Requested-With",    // Header AJAX
            "Access-Control-Request-Method",
            "Access-Control-Request-Headers",
            "X-Custom-Header"      // Vos headers personnalisés si nécessaire
        ));
        
        // Alternative: autoriser tous les headers
        // configuration.setAllowedHeaders(Arrays.asList("*"));
        
        // ====================================================================
        // HEADERS EXPOSÉS
        // ====================================================================
        // Headers que le client peut lire dans la réponse
        configuration.setExposedHeaders(Arrays.asList(
            "Authorization",       // Token dans la réponse
            "Content-Type",
            "Content-Length",
            "X-Total-Count",       // Nombre total d'items (pagination)
            "X-Custom-Header"      // Vos headers personnalisés
        ));
        
        // ====================================================================
        // CREDENTIALS (COOKIES, AUTHORIZATION HEADERS)
        // ====================================================================
        // IMPORTANT: Doit être true si vous utilisez JWT dans le header Authorization
        configuration.setAllowCredentials(true);
        
        // ====================================================================
        // CACHE DE LA REQUÊTE PREFLIGHT
        // ====================================================================
        // Durée (en secondes) pendant laquelle le navigateur peut mettre en cache
        // la réponse de la requête OPTIONS preflight
        configuration.setMaxAge(3600L); // 1 heure
        
        // ====================================================================
        // APPLIQUER LA CONFIGURATION À TOUTES LES ROUTES
        // ====================================================================
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        
        return source;
    }
}
