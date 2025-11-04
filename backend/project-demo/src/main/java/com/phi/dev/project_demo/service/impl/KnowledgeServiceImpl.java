package com.phi.dev.project_demo.service.impl;

import com.phi.dev.project_demo.common.constant.InterestLevel;
import com.phi.dev.project_demo.exception.DuplicateResource;
import com.phi.dev.project_demo.exception.ResourceNotFound;
import com.phi.dev.project_demo.model.Knowledge;
import com.phi.dev.project_demo.repository.KnowledgeRepository;
import com.phi.dev.project_demo.representation.request.KnowledgeRequest;
import com.phi.dev.project_demo.representation.request.KnowledgeUpdateRequest;
import com.phi.dev.project_demo.representation.response.KnowledgeResponse;
import com.phi.dev.project_demo.service.KnowledgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class KnowledgeServiceImpl implements KnowledgeService {

    @Autowired
    private KnowledgeRepository knowledgeRepository;


    @Override
    public KnowledgeResponse createKnowledge(KnowledgeRequest request) {
        // check coi trong db có kiến thức nào cùng tên hay chưa
        Knowledge knowledge = knowledgeRepository.findByKnowledgeName(request.getKnowledgeName());
        if (knowledge != null && knowledge.getKnowledgeName().equals(request.getKnowledgeName())) {
            throw new DuplicateResource("Knowledge already exists with name: " + request.getKnowledgeName());
        }
        // tao mới 1 entity và gọi repo để save vào db -> id
        Knowledge newKnowledge = new Knowledge();
        newKnowledge.setKnowledgeName(request.getKnowledgeName());
        newKnowledge.setDetailedDescription(request.getDetailedDescription());
        newKnowledge.setIsLiked(null);
        newKnowledge.setInterestLevel(InterestLevel.NORMAL.name());
        newKnowledge.setSelfRating(BigDecimal.valueOf(9));


        knowledgeRepository.save(newKnowledge);

        // build request trả về cho client
        KnowledgeResponse knowledgeResponse = new KnowledgeResponse();
        knowledgeResponse.setId(newKnowledge.getId());
        knowledgeResponse.setInterestLevel(newKnowledge.getInterestLevel());
        knowledgeResponse.setSelfRating(newKnowledge.getSelfRating());
        knowledgeResponse.setIsLiked(newKnowledge.getIsLiked());

        return knowledgeResponse;
    }

    @Override
    public List<KnowledgeResponse> getAllKnowledge() {
        // Lấy toàn bộ entity ở trong DB
        List<Knowledge> knowledges = knowledgeRepository.findAll();

        // Build thành response trả về cho client
        List<KnowledgeResponse> responses = new ArrayList<>();
        for (Knowledge knowledge : knowledges) {
            KnowledgeResponse knowledgeResponse = toResponse(knowledge);
            responses.add(knowledgeResponse);
        }
        return responses;
    }

    @Override
    public void updateKnowledge(Long id, KnowledgeUpdateRequest request) {
        /// lay 1 khóa học trong db bằng id
        Optional<Knowledge> knowledgeOpt = knowledgeRepository.findById(id);
        ///  check coi khóa học nó có tồn tại hay k
        if (!knowledgeOpt.isPresent()) {
            throw new ResourceNotFound("Knowledge no exists with name: " + request.getKnowledgeName());
        }
        Knowledge knowledge =  knowledgeOpt.get();

        ///  check trong db có khóa hoc cùng tên chưa
        Knowledge knowledgeExistWithName = knowledgeRepository.findByKnowledgeName(request.getKnowledgeName());
        if (knowledgeExistWithName != null && knowledgeExistWithName.getKnowledgeName().equals(request.getKnowledgeName())) {
            throw new DuplicateResource("Knowledge already exists with name: " + request.getKnowledgeName());
        }

        /// update vào entity
        knowledge.setInterestLevel(request.getInterestLevel().name());
        knowledge.setKnowledgeName(request.getKnowledgeName());
        knowledge.setDetailedDescription(request.getDetailedDescription());
        knowledge.setIsLiked(request.getIsLiked());
        knowledge.setSelfRating(request.getSelfRating());


        ///  update vào trong db
        knowledgeRepository.save(knowledge);
    }

    @Override
    public void deleteKnowledge(Long id) {
        /// lay 1 khoa hoc bang id trong db
        Optional<Knowledge> knowledgeOpt = knowledgeRepository.findById(id);
        /// check coi khóa học nó có tồn tại hay k
        if (!knowledgeOpt.isPresent()) {
            throw new ResourceNotFound("Knowledge no exists with Id: " + id);
        }
        /// xóa trong db
        knowledgeRepository.deleteById(id);
    }

    private KnowledgeResponse toResponse(Knowledge knowledge) {
        KnowledgeResponse response = new KnowledgeResponse();
        response.setId(knowledge.getId());
        response.setKnowledgeName(knowledge.getKnowledgeName());
        response.setDetailedDescription(knowledge.getDetailedDescription());
        response.setIsLiked(knowledge.getIsLiked());
        response.setInterestLevel(knowledge.getInterestLevel());
        response.setSelfRating(knowledge.getSelfRating());
        return response;
    }


}
