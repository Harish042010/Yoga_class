package com.examly.springapp.service;

import com.examly.springapp.model.MembershipType;
import java.util.List;

public interface MembershipTypeService {
    MembershipType createMembershipType(MembershipType membershipType);
    MembershipType updateMembershipType(Long id, MembershipType membershipType);
    List<MembershipType> getAllMembershipTypes();
    MembershipType getMembershipTypeById(Long id);
    List<MembershipType> getMembershipTypesByName(String typeName);
    List<MembershipType> getMembershipTypesByPriceRange(Double min, Double max);
    List<MembershipType> getMembershipTypesByDurationGreaterThan(Integer duration);
    List<MembershipType> getMembershipTypesByPriceLessThan(Double price);
}