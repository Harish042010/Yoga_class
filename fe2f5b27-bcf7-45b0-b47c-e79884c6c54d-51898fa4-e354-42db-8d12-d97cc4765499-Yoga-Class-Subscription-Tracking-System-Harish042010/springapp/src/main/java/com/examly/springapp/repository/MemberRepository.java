package com.examly.springapp.repository;

import com.examly.springapp.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    
    @Query(value = "SELECT * FROM member LIMIT :size OFFSET :offset", nativeQuery = true)
    List<Member> findMembersByPageNative(@Param("offset") int offset, @Param("size") int size);
    
    default List<Member> findMembersByPage(int page, int size) {
        return findMembersByPageNative(page * size, size);
    }
}
