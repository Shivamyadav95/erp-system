package com.erp.controller;

import com.erp.entity.Supplier;
import com.erp.service.SupplierService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierService service;

    public SupplierController(SupplierService service) {
        this.service = service;
    }

    @PostMapping
    public Supplier create(@RequestBody Supplier s) {
        return service.save(s);
    }

    @GetMapping
    public List<Supplier> getAll() {
        return service.getAll();
    }
}