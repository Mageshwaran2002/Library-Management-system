package com.example.library.mapper;

import com.example.library.dto.BorrowingInfoDTO;
import com.example.library.dto.CreateMemberDTO;
import com.example.library.dto.MemberDTO;
import com.example.library.dto.UpdateMemberDTO;
import com.example.library.entity.Member;
import org.springframework.stereotype.Component;

@Component
public class MemberMapper {
    public static MemberDTO response(Member member) {
        if (member == null) return null;
        MemberDTO dto = new MemberDTO();
        dto.setId(member.getId());
        dto.setName(member.getName());
        dto.setEmail(member.getEmail());
        dto.setMembershipDate(member.getMembershipDate());

        member.getBorrowings().forEach(b -> {
            String info = ", Title: " + b.getBook().getTitle()
                    + ", Borrowed: " + b.getBorrowedDate()
                    + ", Returned: " + b.getReturnedDate()
                    + ", Status: " + b.getStatus();

            String stringId = String.valueOf(b.getBook().getId());
            dto.getBorrowings().add(
                    new BorrowingInfoDTO(stringId, info)
            );
        });

        return dto;
    }

    public static Member toEntity(CreateMemberDTO createMemberDTO) {
        if (createMemberDTO == null) return null;

        Member member = new Member();
        member.setName(createMemberDTO.getName());
        member.setEmail(createMemberDTO.getEmail());
        member.setMembershipDate(createMemberDTO.getMembershipDate());

        return member;
    }

    public static void updateExistingMember(UpdateMemberDTO updateMemberDTO, Member existing){
        if (updateMemberDTO == null) return;
        existing.setName(updateMemberDTO.getName());
        existing.setEmail(updateMemberDTO.getEmail());
        existing.setMembershipDate(updateMemberDTO.getMembershipDate());
    }
}
