package com.erp.service;

import com.erp.entity.Supplier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SupplierService {

    private List<Supplier> suppliers = new ArrayList<>();

    public Supplier save(Supplier s) {
        suppliers.add(s);
        return s;
    }

    public List<Supplier> getAll() {
        return suppliers;
    }
}