package com.example.app.service;

import com.example.app.common.exception.CustomException;
import com.example.app.common.exception.ErrorCode;
import com.example.app.domain.member.Member;
import com.example.app.domain.member.MemberRole;
import com.example.app.dto.request.auth.AuthRequest;
import com.example.app.dto.response.jwt.TokenResponse;
import com.example.app.mapper.MemberMapper;
import com.example.app.security.jwt.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final MemberMapper memberMapper;
    private final JwtProvider jwtProvider;
    private final PasswordEncoder passwordEncoder;

    public void signUp(AuthRequest.SignUp request) {
        if (memberMapper.existsByUsername(request.getUsername())) {
            throw new CustomException(ErrorCode.DUPLICATE_USERNAME);
        }
        if (memberMapper.existsByEmail(request.getEmail())) {
            throw new CustomException(ErrorCode.DUPLICATE_EMAIL);
        }

        Member member = Member.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .nickname(request.getNickname())
                .role(MemberRole.ROLE_USER)
                .build();

        memberMapper.insert(member);
    }

    public TokenResponse login(AuthRequest.Login request) {
        Member member = memberMapper.findByUsername(request.getUsername())
                .orElseThrow(() -> new CustomException(ErrorCode.MEMBER_NOT_FOUND));

        if (!passwordEncoder.matches(request.getPassword(), member.getPassword())) {
            throw new CustomException(ErrorCode.INVALID_PASSWORD);
        }

        String accessToken  = jwtProvider.generateAccessToken(member.getUsername());
        String refreshToken = jwtProvider.generateRefreshToken(member.getUsername());

        return TokenResponse.of(accessToken, refreshToken);
    }

    public TokenResponse refresh(AuthRequest.Refresh request) {
        String refreshToken = request.getRefreshToken();

        if (!jwtProvider.validateToken(refreshToken)) {
            throw new CustomException(ErrorCode.UNAUTHORIZED);
        }

        String username    = jwtProvider.extractUsername(refreshToken);
        String accessToken = jwtProvider.generateAccessToken(username);

        return TokenResponse.of(accessToken, refreshToken);
    }
}
