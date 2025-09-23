package com.example.library.controller;

import com.example.library.dto.CreateMemberDTO;
import com.example.library.dto.MemberDTO;
import com.example.library.dto.MemberPageResponse;
import com.example.library.dto.UpdateMemberDTO;
import com.example.library.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {
    @Autowired
    private MemberService memberService;

    @GetMapping("/all")
    public List<MemberDTO> getMembersNoPagination() {
        return memberService.getMembers();
    }

    public ResponseEntity<MemberPageResponse> getMembers(
            Pageable pageable
    ) {
        Page<MemberDTO> page = memberService.getMembers(pageable);

        MemberPageResponse response = new MemberPageResponse(
                page.getContent(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.getNumber(),           // current page (0-based)
                page.getSize(),             // page size
                page.isFirst(),
                page.isLast(),
                page.getNumberOfElements()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberDTO> getMemberById(@PathVariable Long id) {
        MemberDTO dto = memberService.getMemberById(id);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @PostMapping
    public ResponseEntity<MemberDTO> createMember(@Valid @RequestBody CreateMemberDTO createMemberDTO) {
        MemberDTO dto = memberService.createMember(createMemberDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MemberDTO> updateMember(@PathVariable Long id,
                                  @RequestBody UpdateMemberDTO updateMemberDTO) {
        MemberDTO dto = memberService.updateMember(updateMemberDTO, id);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMemberById(@PathVariable Long id) {
        memberService.deleteMember(id);
        return ResponseEntity.noContent().build();
    }
}
