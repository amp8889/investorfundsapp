package com.skillstorm.projectone.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillstorm.projectone.models.Fund;
import com.skillstorm.projectone.services.FundService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;


@CrossOrigin(origins = {"http://127.0.0.1:3000" , "http://localhost:8080", "http://127.0.0.1:5500", "http://localhost:5500", "*"})      // don't want @CrossOriging("*") - this allows everything
@RestController
@RequestMapping("/api/v1/funds")
public class FundController {


    private final FundService service;

    public FundController(FundService service){
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Fund>> getAllFunds() {
        return ResponseEntity.ok(service.getAllFunds());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fund> getFundById(@PathVariable int id) {
        return ResponseEntity.ok(service.getFundById(id));
    }



    @GetMapping("/name")
    public ResponseEntity<List<Fund>> getFundByName(@RequestParam String name) {
        return ResponseEntity.ok(service.getFundByName(name));
    }
    


    @PostMapping
    public ResponseEntity<Fund> createFund(@RequestBody Fund fund) {
        return ResponseEntity.ok(service.createFund(fund));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Fund> updateFund(@PathVariable Integer id, @Valid @RequestBody Fund newFund) {
        Fund existingFund = service.getFundById(id);
        if (existingFund == null) {
            return ResponseEntity.notFound().build();
        }

        return new ResponseEntity<>(service.updateFund(id, newFund), HttpStatus.OK);
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFund(@PathVariable int id) {
        service.deleteFund(id);
        return ResponseEntity.noContent().build();
    }

}
