package com.tugbaaydin.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tugbaaydin.controller.IMemberController;
import com.tugbaaydin.dto.MemberDto;
import com.tugbaaydin.service.IMemberService;

import jakarta.validation.Valid;
@RestController
@RequestMapping(path = "/rest/api/members")
public class MemberControllerImpl implements IMemberController{
	@Autowired
	private IMemberService memberService;
	
	@PostMapping("/save")
	@Override
	public MemberDto saveMember(@Valid @RequestBody MemberDto memberDto) {
		return memberService.saveMember(memberDto);
	}
	@GetMapping("/list/{id}")
	@Override
	public MemberDto getMemberById(@PathVariable Long id) {
		return memberService.getMemberById(id);
	}
	@GetMapping("/list")
	@Override
	public List<MemberDto> getAllMembers() {
		return memberService.getAllMembers();
	}
	@PutMapping("/update/{id}")
	@Override
	public MemberDto updateMember(@PathVariable Long id, @Valid @RequestBody MemberDto memberDto) {
		return memberService.updateMember(id, memberDto);
	}
	@DeleteMapping("/delete/{id}")
	@Override
	public void deleteMember(@PathVariable Long id) {
		memberService.deleteMember(id);
		
	}

}
