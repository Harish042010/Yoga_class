package com.examly.springapp.controller;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.service.MembershipTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {
    
    @Autowired
    private MembershipTypeService membershipTypeService;
    
    @PostMapping
    public ResponseEntity<MembershipType> createMembershipType(@RequestBody MembershipType membershipType) {
        MembershipType created = membershipTypeService.createMembershipType(membershipType);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MembershipType> updateMembershipType(@PathVariable Long id, @RequestBody MembershipType membershipType) {
        MembershipType updated = membershipTypeService.updateMembershipType(id, membershipType);
        return ResponseEntity.ok(updated);
    }
    
    @GetMapping
    public ResponseEntity<List<MembershipType>> getAllMembershipTypes() {
        List<MembershipType> types = membershipTypeService.getAllMembershipTypes();
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MembershipType> getMembershipTypeById(@PathVariable Long id) {
        MembershipType type = membershipTypeService.getMembershipTypeById(id);
        return ResponseEntity.ok(type);
    }
    
    @GetMapping("/name/{typeName}")
    public ResponseEntity<?> getMembershipTypesByName(@PathVariable String typeName) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByName(typeName);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/price")
    public ResponseEntity<List<MembershipType>> getMembershipTypesByPriceRange(@RequestParam Double min, @RequestParam Double max) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByPriceRange(min, max);
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/duration-greater/{duration}")
    public ResponseEntity<?> getMembershipTypesByDurationGreaterThan(@PathVariable Integer duration) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByDurationGreaterThan(duration);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found with duration greater than " + duration);
        }
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getMembershipTypesByPriceLessThan(@PathVariable Double price) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByPriceLessThan(price);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }
}
