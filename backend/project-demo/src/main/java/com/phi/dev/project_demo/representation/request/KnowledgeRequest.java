package com.phi.dev.project_demo.representation.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeRequest {
    private String knowledgeName;          // Tên kiến thức
    private String detailedDescription;    // Mô tả chi tiết
}