package com.phi.dev.project_demo.representation.request;


import com.phi.dev.project_demo.common.constant.InterestLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeUpdateRequest {
    private String knowledgeName;
    private String detailedDescription;
    private Boolean isLiked;
    private InterestLevel interestLevel;
    private BigDecimal selfRating;   // dùng Double để dễ nhận từ JSON
}
