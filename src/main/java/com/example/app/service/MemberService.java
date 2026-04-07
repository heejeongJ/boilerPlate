package com.example.app.service;

import com.example.app.common.exception.CustomException;
import com.example.app.common.exception.ErrorCode;
import com.example.app.domain.member.Member;
import com.example.app.dto.response.member.MemberResponse;
import com.example.app.mapper.MemberMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberMapper memberMapper;

    public MemberResponse getMyInfo(Long memberId) {
        Member member = memberMapper.findById(memberId)
                .orElseThrow(() -> new CustomException(ErrorCode.MEMBER_NOT_FOUND));
        return MemberResponse.from(member);
    }

    public MemberResponse getMember(Long memberId) {
        Member member = memberMapper.findById(memberId)
                .orElseThrow(() -> new CustomException(ErrorCode.MEMBER_NOT_FOUND));
        return MemberResponse.from(member);
    }

    public void deleteMember(Long requesterId, Long targetMemberId) {
        if (!requesterId.equals(targetMemberId)) {
            throw new CustomException(ErrorCode.FORBIDDEN);
        }
        memberMapper.findById(targetMemberId)
                .orElseThrow(() -> new CustomException(ErrorCode.MEMBER_NOT_FOUND));
        memberMapper.deleteById(targetMemberId);
    }
}
