package com.microservices.audit_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.microservices.audit_service.document.Audit;
import com.microservices.audit_service.repository.AuditRepository;

@Service
public class AuditService implements IAuditService {

    private final AuditRepository auditRepository;

    public AuditService(AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    @Override
    public List<Audit> findAllAudits() {
        return auditRepository.findAll();
    }

    @Override
    public Audit createAudit(Audit audit) {
        return auditRepository.save(audit);
    }

}
