package com.localloop.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ListingResponse {
    private Long id;
    
    @JsonProperty("user_id")
    private Long userId;
    
    private String title;
    private String description;
    private BigDecimal price;
    
    @JsonProperty("image_url")
    private String imageUrl;
    
    private String status;
    
    @JsonProperty("created_at")
    private LocalDateTime createdAt;
    
    // Joined fields from the User table
    @JsonProperty("full_name")
    private String fullName;
    
    @JsonProperty("reputation_score")
    private Integer reputationScore;
}