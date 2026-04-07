package com.example.app.service;

import com.example.app.common.exception.CustomException;
import com.example.app.common.exception.ErrorCode;
import com.example.app.common.response.PageResponse;
import com.example.app.domain.board.Board;
import com.example.app.domain.member.Member;
import com.example.app.dto.request.board.BoardRequest;
import com.example.app.dto.response.board.BoardResponse;
import com.example.app.mapper.BoardMapper;
import com.example.app.mapper.MemberMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardMapper boardMapper;
    private final MemberMapper memberMapper;

    public BoardResponse create(Long memberId, BoardRequest.Create request) {
        Member member = memberMapper.findById(memberId)
                .orElseThrow(() -> new CustomException(ErrorCode.MEMBER_NOT_FOUND));

        Board board = Board.builder()
                .memberId(memberId)
                .authorNickname(member.getNickname())
                .title(request.getTitle())
                .content(request.getContent())
                .build();

        boardMapper.insert(board);
        return BoardResponse.from(board);
    }

    public BoardResponse getBoard(Long boardId) {
        Board board = boardMapper.findById(boardId)
                .orElseThrow(() -> new CustomException(ErrorCode.BOARD_NOT_FOUND));
        boardMapper.incrementViewCount(boardId);
        return BoardResponse.from(board);
    }

    public PageResponse<BoardResponse> getBoards(BoardRequest.Search search) {
        List<BoardResponse> content = boardMapper.findAll(search).stream()
                .map(BoardResponse::from)
                .toList();
        long totalCount = boardMapper.countAll(search);

        return PageResponse.of(content, search.getPage(), search.getSize(), totalCount);
    }

    public BoardResponse update(Long memberId, Long boardId, BoardRequest.Update request) {
        Board board = boardMapper.findById(boardId)
                .orElseThrow(() -> new CustomException(ErrorCode.BOARD_NOT_FOUND));

        if (!board.getMemberId().equals(memberId)) {
            throw new CustomException(ErrorCode.BOARD_UNAUTHORIZED);
        }

        Board updated = Board.builder()
                .boardId(boardId)
                .memberId(board.getMemberId())
                .authorNickname(board.getAuthorNickname())
                .title(request.getTitle())
                .content(request.getContent())
                .viewCount(board.getViewCount())
                .build();

        boardMapper.update(updated);
        return BoardResponse.from(updated);
    }

    public void delete(Long memberId, Long boardId) {
        Board board = boardMapper.findById(boardId)
                .orElseThrow(() -> new CustomException(ErrorCode.BOARD_NOT_FOUND));

        if (!board.getMemberId().equals(memberId)) {
            throw new CustomException(ErrorCode.BOARD_UNAUTHORIZED);
        }

        boardMapper.deleteById(boardId);
    }
}
