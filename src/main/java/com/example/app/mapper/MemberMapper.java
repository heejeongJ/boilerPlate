package com.example.app.mapper;

import com.example.app.domain.member.Member;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Optional;

@Mapper
public interface MemberMapper {

    void insert(Member member);

    Optional<Member> findById(@Param("memberId") Long memberId);

    Optional<Member> findByUsername(@Param("username") String username);

    Optional<Member> findByEmail(@Param("email") String email);

    boolean existsByUsername(@Param("username") String username);

    boolean existsByEmail(@Param("email") String email);

    void update(Member member);

    void deleteById(@Param("memberId") Long memberId);
}
