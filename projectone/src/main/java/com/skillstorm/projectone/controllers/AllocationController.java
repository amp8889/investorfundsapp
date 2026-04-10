package com.skillstorm.projectone.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.skillstorm.projectone.models.Allocation;
import com.skillstorm.projectone.models.Fund;
import com.skillstorm.projectone.services.AllocationService;

import jakarta.validation.Valid;


@CrossOrigin(origins = {"http://127.0.0.1:3000", "http://localhost:8080", "http://127.0.0.1:5500", "http://localhost:5500", "*"}, methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS} )      // don't want @CrossOriging("*") - this allows everything
@RestController
@RequestMapping("/api/v1/allocations")
public class AllocationController {



    private final AllocationService service;

    public AllocationController(AllocationService service){
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Allocation>> getAllAllocations() {
        return ResponseEntity.ok(service.getAllAllocations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Allocation> getAllocationById(@PathVariable int id) {
        return ResponseEntity.ok(service.getAllocationById(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Allocation> updateAllocation(@PathVariable Integer id, @Valid @RequestBody Allocation newAllocation) {
        Allocation existingAllocation = service.getAllocationById(id);
        if (existingAllocation == null) {
            return ResponseEntity.notFound().build();
        }

        return new ResponseEntity<>(service.updateAllocation(id, newAllocation), HttpStatus.OK);
    }




   @PostMapping
    public ResponseEntity<Allocation> createAllocation(@RequestBody Allocation allocation) {
        return ResponseEntity.ok(service.createAllocation(allocation));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAllocation(@PathVariable int id) {
        service.deleteAllocation(id);
        return ResponseEntity.noContent().build();
    }




}
