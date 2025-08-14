package com.tugbaaydin.controller;

import java.util.List;

import com.tugbaaydin.dto.MemberDto;

public interface IMemberController {
	MemberDto saveMember(MemberDto memberDto);
	MemberDto getMemberById(Long id);
	List<MemberDto> getAllMembers();
	MemberDto updateMember(Long id, MemberDto memberDto);
	void deleteMember(Long id);
}
