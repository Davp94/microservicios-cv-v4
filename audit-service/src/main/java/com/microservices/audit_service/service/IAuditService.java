package com.microservices.audit_service.service;

import java.util.List;

import com.microservices.audit_service.document.Audit;

public interface IAuditService {

    List<Audit> findAllAudits();

    Audit createAudit(Audit audit);
}
