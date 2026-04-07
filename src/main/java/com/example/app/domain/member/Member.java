package com.example.app.domain.member;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class Member {
    private Long memberId;
    private String username;
    private String password;
    private String email;
    private String nickname;
    private MemberRole role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
