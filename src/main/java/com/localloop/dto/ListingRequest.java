package com.localloop.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ListingRequest {
    private String title;
    private String description;
    private BigDecimal price;
    
    @JsonProperty("image_url")
    private String imageUrl;
    
    private String status;
}