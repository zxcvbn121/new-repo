package com.phi.dev.project_demo.repository;

import com.phi.dev.project_demo.model.Knowledge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface KnowledgeRepository extends JpaRepository<Knowledge, Long> {
    Knowledge findByKnowledgeName(String knowledgeName);

    Knowledge save(Knowledge knowledge);
}
