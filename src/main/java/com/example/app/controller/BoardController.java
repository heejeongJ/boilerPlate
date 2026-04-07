package com.example.app.controller;

import com.example.app.common.response.ApiResponse;
import com.example.app.common.response.PageResponse;
import com.example.app.common.util.SecurityUtil;
import com.example.app.dto.request.board.BoardRequest;
import com.example.app.dto.response.board.BoardResponse;
import com.example.app.service.BoardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    /** 게시글 작성 */
    @PostMapping
    public ResponseEntity<ApiResponse<BoardResponse>> create(
            @Valid @RequestBody BoardRequest.Create request) {
        Long memberId = SecurityUtil.getCurrentMemberId();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(boardService.create(memberId, request)));
    }

    /** 게시글 단건 조회 */
    @GetMapping("/{boardId}")
    public ResponseEntity<ApiResponse<BoardResponse>> getBoard(@PathVariable Long boardId) {
        return ResponseEntity.ok(ApiResponse.ok(boardService.getBoard(boardId)));
    }

    /** 게시글 목록 조회 (페이징 + 검색) */
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<BoardResponse>>> getBoards(
            @ModelAttribute BoardRequest.Search search) {
        return ResponseEntity.ok(ApiResponse.ok(boardService.getBoards(search)));
    }

    /** 게시글 수정 */
    @PutMapping("/{boardId}")
    public ResponseEntity<ApiResponse<BoardResponse>> update(
            @PathVariable Long boardId,
            @Valid @RequestBody BoardRequest.Update request) {
        Long memberId = SecurityUtil.getCurrentMemberId();
        return ResponseEntity.ok(ApiResponse.ok(boardService.update(memberId, boardId, request)));
    }

    /** 게시글 삭제 */
    @DeleteMapping("/{boardId}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long boardId) {
        Long memberId = SecurityUtil.getCurrentMemberId();
        boardService.delete(memberId, boardId);
        return ResponseEntity.ok(ApiResponse.ok("게시글이 삭제되었습니다.", null));
    }
}
