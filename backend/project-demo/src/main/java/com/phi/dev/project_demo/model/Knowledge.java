package com.phi.dev.project_demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "KNOWLEDGE")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Knowledge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Tương thích với Oracle IDENTITY
    @Column(name = "id")
    private Long id;

    @Column(name = "knowledge_name", nullable = false, length = 255)
    private String knowledgeName;

    @Lob
    @Column(name = "detailed_description")
    private String detailedDescription;

    @Column(name = "is_liked")
    private Boolean isLiked;

    @Column(name = "interest_level", length = 20)
    private String interestLevel;

    @Column(name = "self_rating", precision = 4, scale = 1)
    private BigDecimal selfRating;

}
