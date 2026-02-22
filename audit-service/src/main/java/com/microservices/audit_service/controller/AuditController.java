package com.microservices.audit_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservices.audit_service.document.Audit;
import com.microservices.audit_service.service.IAuditService;

@RestController
@RequestMapping("/audit")
public class AuditController {

    private final IAuditService auditService;

    public AuditController(IAuditService auditService) {
        this.auditService = auditService;
    }

    @GetMapping
    public ResponseEntity<List<Audit>> getAllAudits() {
        List<Audit> audits = auditService.findAllAudits();
        return ResponseEntity.ok(audits);
    }

    @PostMapping
    public ResponseEntity<Audit> createAudit(@RequestBody Audit audit) {
        Audit createdAudit = auditService.createAudit(audit);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAudit);
    }

}
