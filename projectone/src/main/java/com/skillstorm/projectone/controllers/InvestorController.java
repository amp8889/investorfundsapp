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
import org.springframework.web.bind.annotation.RestController;

import com.skillstorm.projectone.models.Investor;
import com.skillstorm.projectone.services.InvestorService;

import jakarta.validation.Valid;


@CrossOrigin(origins = {"http://127.0.0.1:3000", "http://localhost:8080", "http://127.0.0.1:5500", "http://localhost:5500", "*"})      // don't want @CrossOriging("*") - this allows everything
@RestController
@RequestMapping("/api/v1/investors")
public class InvestorController {



    private final InvestorService service;

    public InvestorController(InvestorService service){
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Investor>> getAllInvestors() {
        return ResponseEntity.ok(service.getAllInvestors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Investor> getInvestorById(@PathVariable int id) {
        return ResponseEntity.ok(service.getInvestorById(id));
    }





    @PostMapping
    public ResponseEntity<Investor> createInvestor(@RequestBody Investor investor) {
        return ResponseEntity.ok(service.createInvestor(investor));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Investor> updateInvestor(@PathVariable Integer id, @Valid @RequestBody Investor newInvestor) {
        Investor existingInvestor = service.getInvestorById(id);
        if (existingInvestor == null) {
            return ResponseEntity.notFound().build();
        }

        return new ResponseEntity<>(service.updateInvestor(id, newInvestor), HttpStatus.OK);
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInvestor(@PathVariable int id) {
        service.deleteInvestor(id);
        return ResponseEntity.noContent().build();
    }

}
