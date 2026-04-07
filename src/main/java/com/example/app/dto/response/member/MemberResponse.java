package com.example.app.dto.response.member;

import com.example.app.domain.member.Member;
import com.example.app.domain.member.MemberRole;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class MemberResponse {
    private final Long memberId;
    private final String username;
    private final String email;
    private final String nickname;
    private final MemberRole role;
    private final LocalDateTime createdAt;

    public static MemberResponse from(Member member) {
        return MemberResponse.builder()
                .memberId(member.getMemberId())
                .username(member.getUsername())
                .email(member.getEmail())
                .nickname(member.getNickname())
                .role(member.getRole())
                .createdAt(member.getCreatedAt())
                .build();
    }
}
