package com.phi.dev.project_demo.service;

import com.phi.dev.project_demo.representation.request.KnowledgeRequest;
import com.phi.dev.project_demo.representation.request.KnowledgeUpdateRequest;
import com.phi.dev.project_demo.representation.response.KnowledgeResponse;

import java.util.List;

public interface KnowledgeService {
    KnowledgeResponse createKnowledge(KnowledgeRequest request);
    List<KnowledgeResponse> getAllKnowledge();
    void updateKnowledge(Long id , KnowledgeUpdateRequest request);

    void deleteKnowledge(Long id);
}
