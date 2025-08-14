package com.tugbaaydin.mapper;

import org.mapstruct.Mapper;

import com.tugbaaydin.dto.MemberDto;
import com.tugbaaydin.entity.Member;
@Mapper(componentModel = "spring")
public class MemberMapper {
	public MemberDto toDto(Member member) {
        if (member == null) return null;

        return MemberDto.builder()
                .id(member.getId())
                .name(member.getName())
                .email(member.getEmail())
                .build();
    }

    public Member toEntity(MemberDto dto) {
        if (dto == null) return null;

        return Member.builder()
                .id(dto.getId())
                .name(dto.getName())
                .email(dto.getEmail())
                .build();
    }
}
