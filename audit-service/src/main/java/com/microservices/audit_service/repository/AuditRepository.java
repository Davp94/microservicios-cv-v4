package com.microservices.audit_service.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.microservices.audit_service.document.Audit;

public interface AuditRepository extends MongoRepository<Audit, String>{

}
