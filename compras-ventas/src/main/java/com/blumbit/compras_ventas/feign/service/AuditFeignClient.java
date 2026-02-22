package com.blumbit.compras_ventas.feign.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;

import com.blumbit.compras_ventas.feign.dto.Audit;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@FeignClient(name = "audit-service", url = "${feign.client.url}")
public interface AuditFeignClient {

    @PostMapping("/audit")
    public ResponseEntity<Audit> createAudit(@RequestBody Audit audit);
}
