package com.phi.dev.project_demo.controller;

import com.phi.dev.project_demo.model.Employee;
import com.phi.dev.project_demo.repository.EmployeeRepository;
import com.phi.dev.project_demo.representation.request.KnowledgeRequest;
import com.phi.dev.project_demo.representation.request.KnowledgeUpdateRequest;
import com.phi.dev.project_demo.representation.response.KnowledgeResponse;
import com.phi.dev.project_demo.service.KnowledgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/knowledge")
@CrossOrigin(origins = "http://localhost:4200") // Cho phép Angular gọi API
public class KnowledgeController {

    @Autowired
    private KnowledgeService knowledgeService;

    @PostMapping()
    public ResponseEntity<KnowledgeResponse> createKnowledge(@RequestBody KnowledgeRequest request) {
        return ResponseEntity.created(null).body(knowledgeService.createKnowledge(request));
    }

    @GetMapping()
    public ResponseEntity<List<KnowledgeResponse>> getAllKnowledge() {
        List<KnowledgeResponse> responses = knowledgeService.getAllKnowledge();
        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateKnowledge(
            @PathVariable Long id,
            @RequestBody KnowledgeUpdateRequest request) {

        knowledgeService.updateKnowledge(id, request);
        return ResponseEntity.ok("Update successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteKnowledge(@PathVariable Long id) {
        knowledgeService.deleteKnowledge(id);
        return ResponseEntity.ok("Delete successfully");
    }






}