package com.example.app.mapper;

import com.example.app.domain.board.Board;
import com.example.app.dto.request.board.BoardRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface BoardMapper {

    void insert(Board board);

    Optional<Board> findById(@Param("boardId") Long boardId);

    List<Board> findAll(BoardRequest.Search search);

    long countAll(BoardRequest.Search search);

    void update(Board board);

    void incrementViewCount(@Param("boardId") Long boardId);

    void deleteById(@Param("boardId") Long boardId);
}
