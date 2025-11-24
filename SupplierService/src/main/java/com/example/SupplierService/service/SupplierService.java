package com.example.SupplierService.service;

import com.example.SupplierService.dto.SupplierDTO;
import com.example.SupplierService.entity.Supplier;
import com.example.SupplierService.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    public SupplierDTO createSupplier(SupplierDTO supplierDTO) {
        Supplier supplier = new Supplier();
        supplier.setName(supplierDTO.getName());
        supplier.setContact(supplierDTO.getContact());
        supplier.setLocation(supplierDTO.getLocation());
        supplier.setNotes(supplierDTO.getNotes());

        Supplier savedSupplier = supplierRepository.save(supplier);
        System.out.println(" Supplier created: " + savedSupplier.getName() + " (ID: " + savedSupplier.getId() + ")");

        return convertToDTO(savedSupplier);
    }

    public SupplierDTO getSupplierById(Long id) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + id));
        return convertToDTO(supplier);
    }

    public List<SupplierDTO> getAllSuppliers() {
        return supplierRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public SupplierDTO updateSupplier(Long id, SupplierDTO supplierDTO) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + id));

        supplier.setName(supplierDTO.getName());
        supplier.setContact(supplierDTO.getContact());
        supplier.setLocation(supplierDTO.getLocation());
        supplier.setNotes(supplierDTO.getNotes());

        Supplier updatedSupplier = supplierRepository.save(supplier);
        System.out.println(" Supplier updated: " + updatedSupplier.getName() + " (ID: " + updatedSupplier.getId() + ")");

        return convertToDTO(updatedSupplier);
    }

    public void deleteSupplier(Long id) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + id));
        supplierRepository.deleteById(id);
        System.out.println(" Supplier deleted: ID " + id);
    }

    private SupplierDTO convertToDTO(Supplier supplier) {
        SupplierDTO dto = new SupplierDTO();
        dto.setId(supplier.getId());
        dto.setName(supplier.getName());
        dto.setContact(supplier.getContact());
        dto.setLocation(supplier.getLocation());
        dto.setNotes(supplier.getNotes());
        return dto;
    }
}

