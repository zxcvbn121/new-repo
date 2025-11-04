package com.phi.dev.project_demo.representation.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeResponse {
    private Long id;
    private String knowledgeName;
    private String detailedDescription;
    private Boolean isLiked;
    private String interestLevel;
    private BigDecimal selfRating;
}