package com.example.app.controller;

import com.example.app.common.response.ApiResponse;
import com.example.app.common.util.SecurityUtil;
import com.example.app.dto.response.member.MemberResponse;
import com.example.app.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    /** 내 정보 조회 */
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<MemberResponse>> getMyInfo() {
        Long memberId = SecurityUtil.getCurrentMemberId();
        return ResponseEntity.ok(ApiResponse.ok(memberService.getMyInfo(memberId)));
    }

    /** 특정 회원 정보 조회 */
    @GetMapping("/{memberId}")
    public ResponseEntity<ApiResponse<MemberResponse>> getMember(@PathVariable Long memberId) {
        return ResponseEntity.ok(ApiResponse.ok(memberService.getMember(memberId)));
    }

    /** 회원 탈퇴 */
    @DeleteMapping("/me")
    public ResponseEntity<ApiResponse<Void>> deleteMember() {
        Long memberId = SecurityUtil.getCurrentMemberId();
        memberService.deleteMember(memberId, memberId);
        return ResponseEntity.ok(ApiResponse.ok("회원 탈퇴가 완료되었습니다.", null));
    }
}
