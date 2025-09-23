package com.example.library.service.impl;

import com.example.library.dto.CreateMemberDTO;
import com.example.library.dto.MemberDTO;
import com.example.library.dto.UpdateMemberDTO;
import com.example.library.entity.Member;
import com.example.library.exception.MemberNotFoundException;
import com.example.library.mapper.MemberMapper;
import com.example.library.repository.MemberRepository;
import com.example.library.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MemberServiceImpl implements MemberService {
    @Autowired
    private MemberRepository memberRepository;

    @Override
    public List<MemberDTO> getMembers() {
        return memberRepository.findAll().stream()
                .map(MemberMapper::response)
                .collect(Collectors.toList());
    }

    @Override
    public Page<MemberDTO> getMembers(Pageable pageable) {
        Page<Member> page = memberRepository.findAll(pageable);

        return page.map(MemberMapper::response);
    }

    @Override
    public MemberDTO getMemberById(Long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException("Member does not exist by this id: " + id));

        return MemberMapper.response(member);
    }

    @Override
    public MemberDTO createMember(CreateMemberDTO createMemberDTO) {
        if (memberRepository.existsByEmail(createMemberDTO.getEmail())) {
            throw new IllegalArgumentException("Member already exists with this Email: " + createMemberDTO.getEmail());
        }

        Member member = MemberMapper.toEntity(createMemberDTO);
        Member saved = memberRepository.save(member);

        return MemberMapper.response(saved);
    }

    @Override
    public MemberDTO updateMember(UpdateMemberDTO updateMemberDTO, Long id) {
        Member existing = memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException("Member does not exist by this id: " + id));

        MemberMapper.updateExistingMember(updateMemberDTO, existing);
        Member member = memberRepository.save(existing);

        return MemberMapper.response(member);
    }

    @Override
    public void deleteMember(Long id) {
        if (!memberRepository.existsById(id)) {
            throw new MemberNotFoundException("Member does not exist by this id: " + id);
        }

        memberRepository.deleteById(id);
    }
}
