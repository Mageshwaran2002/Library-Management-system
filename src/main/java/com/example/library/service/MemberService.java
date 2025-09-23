package com.example.library.service;

import com.example.library.dto.CreateMemberDTO;
import com.example.library.dto.MemberDTO;
import com.example.library.dto.UpdateMemberDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface MemberService {
    List<MemberDTO> getMembers();
    Page<MemberDTO> getMembers(Pageable pageable);
    MemberDTO getMemberById(Long id);
    MemberDTO createMember(CreateMemberDTO createMemberDTO);
    MemberDTO updateMember(UpdateMemberDTO updateMemberDTO, Long id);
    void deleteMember(Long id);
}
