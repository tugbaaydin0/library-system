package com.tugbaaydin.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tugbaaydin.dto.MemberDto;
import com.tugbaaydin.entity.Member;
import com.tugbaaydin.exception.ResourceNotFoundException;
import com.tugbaaydin.mapper.MemberMapper;
import com.tugbaaydin.repository.MemberRepository;
import com.tugbaaydin.service.IMemberService;
@Service
public class MemberServiceImpl implements IMemberService{
	@Autowired
	private MemberRepository memberRepository;
	@Autowired
	private MemberMapper memberMapper;
	
	@Override
	public MemberDto saveMember(MemberDto memberDto) {
		Member member = memberMapper.toEntity(memberDto);
		return memberMapper.toDto(memberRepository.save(member));
	}

	@Override
	public MemberDto getMemberById(Long id) {
		Member member = memberRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Üye bulunamadı: " + id));
	    return memberMapper.toDto(member);
	}

	@Override
	public List<MemberDto> getAllMembers() {
		return memberRepository.findAll()
				.stream()
				.map(memberMapper::toDto)
				.collect(Collectors.toList());
	}

	@Override
	public MemberDto updateMember(Long id, MemberDto memberDto) {
		Member member = memberRepository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Güncellenecek üye bulunamadı: " + id));
		member.setName(memberDto.getName());
		member.setEmail(memberDto.getEmail());
		return memberMapper.toDto(memberRepository.save(member));
	}

	@Override
	public void deleteMember(Long id) {
		memberRepository.deleteById(id);
		
	}

}
