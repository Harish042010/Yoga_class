package com.examly.springapp.service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Membership;
import com.examly.springapp.repository.MembershipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembershipServiceImpl implements MembershipService {

    @Autowired
    private MembershipRepository membershipRepository;

    @Override
    public Membership createMembership(Membership membership) {
        return membershipRepository.save(membership);
    }

    @Override
    public Membership getMembershipById(Long id) {
        return membershipRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Membership not found with id " + id));
    }

    @Override
    public List<Membership> getAllMemberships() {
        return membershipRepository.findAll();
    }

    @Override
    public Membership updateMembership(Long id, Membership membership) {
        Membership existing = getMembershipById(id);
        existing.setMemberId(membership.getMemberId());
        existing.setTypeId(membership.getTypeId());
        existing.setStartDate(membership.getStartDate());
        existing.setEndDate(membership.getEndDate());
        return membershipRepository.save(existing);
    }

    @Override
    public void deleteMembership(Long id) {
        Membership existing = getMembershipById(id);
        membershipRepository.delete(existing);
    }
}
