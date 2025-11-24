package com.example.TransactionService.client;

import com.example.TransactionService.dto.SupplierDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class SupplierServiceClient {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${SUPPLIER_SERVICE_URL:http://localhost:8082}")
    private String supplierServiceUrl;

    public SupplierDTO getSupplierById(Long id) {
        String url = supplierServiceUrl + "/api/suppliers/" + id;
        return restTemplate.getForObject(url, SupplierDTO.class);
    }
}

