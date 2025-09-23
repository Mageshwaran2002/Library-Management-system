package com.example.library.service.impl;

import com.example.library.dto.BorrowingDTO;
import com.example.library.dto.CreateBorrowingDTO;
import com.example.library.dto.MemberDTO;
import com.example.library.dto.UpdateBorrowingDTO;
import com.example.library.entity.Book;
import com.example.library.entity.Borrowing;
import com.example.library.entity.Member;
import com.example.library.mapper.BorrowingMapper;
import com.example.library.mapper.MemberMapper;
import com.example.library.repository.BookRepository;
import com.example.library.repository.BorrowingRepository;
import com.example.library.repository.MemberRepository;
import com.example.library.service.BorrowingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BorrowingServiceImpl implements BorrowingService {

    @Autowired
    private BorrowingRepository borrowingRepository;
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private MemberRepository memberRepository;

    @Override
    public List<BorrowingDTO> getBorrowings() {
        return borrowingRepository.findAll().stream()
                .map(BorrowingMapper::response)
                .collect(Collectors.toList());
    }

    @Override
    public List<MemberDTO> getMembersByBook(String title) {
        return borrowingRepository.findMembersByBookTitle(title)
                .stream()
                .map(MemberMapper::response)
                .collect(Collectors.toList());
    }

    @Override
    public BorrowingDTO getBorrowingById(Long id) {
        Borrowing borrowing = borrowingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Borrowing not found"));

        return BorrowingMapper.response(borrowing);
    }

    @Override
    public BorrowingDTO createBorrowing(CreateBorrowingDTO createBorrowingDTO) {
        if (borrowingRepository.existsByBook_IdAndMember_IdAndStatus(createBorrowingDTO.getBook_id(), createBorrowingDTO.getMember_id(), createBorrowingDTO.getStatus())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Borrowing not found!");
        }
        Book book = bookRepository.findById(createBorrowingDTO.getBook_id())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "book not found"));
        Member member = memberRepository.findById(createBorrowingDTO.getMember_id())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "member not found"));
        Borrowing borrowing = BorrowingMapper.toEntity(createBorrowingDTO, book, member);
        Borrowing saved = borrowingRepository.save(borrowing);

        return BorrowingMapper.response(saved);
    }

    @Override
    public BorrowingDTO updateBorrowing(UpdateBorrowingDTO updateBorrowingDTO, Long id) {
        Borrowing existing = borrowingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "borrowing not found"));

        BorrowingMapper.updateExisting(updateBorrowingDTO, existing);
        Borrowing borrowing = borrowingRepository.save(existing);

        return BorrowingMapper.response(borrowing);
    }

    @Override
    public void deleteBorrowing(Long id) {
        if (!borrowingRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Borrowing not found");
        }

        borrowingRepository.deleteById(id);
    }
}
