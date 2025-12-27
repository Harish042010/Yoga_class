package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;

@Service
public class MemberServiceImpl implements MemberService {
    
    @Autowired
    private MemberRepository memberRepository;
    
    @Override
    public List<Member> getMembersByPage(int page, int size) {
        return memberRepository.findMembersByPage(page, size);
    }
    
    @Override
    public Member createMember(Member member) {
        return memberRepository.save(member);
    }
    
    @Override
    public Member getMemberById(Long id) {
        return memberRepository.findById(id).orElseThrow(() -> new com.examly.springapp.exception.ResourceNotFoundException("Member not found with id " + id));
    }
    
    @Override
    public Member updateMember(Long id, Member member) {
        Member existing = memberRepository.findById(id).orElseThrow(() -> new com.examly.springapp.exception.ResourceNotFoundException("Member not found with id " + id));
        existing.setName(member.getName());
        existing.setEmail(member.getEmail());
        return memberRepository.save(existing);
    }
}