package com.gymflow.service;

import com.gymflow.model.Member;
import com.gymflow.repository.MemberRepository;
import java.util.ArrayList;

public class MemberService {

    private MemberRepository memberRepository;

    public MemberService() {
        memberRepository = new MemberRepository();
    }

    public void addMember(Member member) {

        if (member.getName() == null || member.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Member name cannot be empty");
        }

        if (member.getEmail() == null || !member.getEmail().contains("@")) {
            throw new IllegalArgumentException("Please enter a valid email");
        }

        if (memberRepository.findMemberById(member.getMemberId()) != null) {
            throw new IllegalArgumentException("Member ID already exists");
        }

        memberRepository.addMember(member);
    }

    public ArrayList<Member> getAllMembers() {
        return memberRepository.getAllMembers();
    }

    public void updateMember(Member member) {
        if (memberRepository.findMemberById(member.getMemberId()) == null) {
            throw new IllegalArgumentException("Member not found");
        }

        memberRepository.updateMember(member);
    }

    public void deleteMember(int memberId) {
        if (memberRepository.findMemberById(memberId) == null) {
            throw new IllegalArgumentException("Member not found");
        }

        memberRepository.deleteMember(memberId);
    }
}
