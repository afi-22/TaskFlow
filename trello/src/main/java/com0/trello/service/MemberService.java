package com0.trello.service;
import com0.trello.model.Member;
import com0.trello.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MemberService {
    @Autowired
    MemberRepository memberRepository;
    public String createMember(Member member){
        int user_id;
        int project_id;
        String title;
        int userid;
        int Workspace_id;
        memberRepository.save(member);
        return "Data for the members have been successfully created!";


    }
}
