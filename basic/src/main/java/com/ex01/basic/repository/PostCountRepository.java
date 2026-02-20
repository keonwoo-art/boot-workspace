package com.ex01.basic.repository;

import com.ex01.basic.entity.PostCountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostCountRepository extends JpaRepository<PostCountEntity, Long> {
    boolean existsByMemberEntity_IdAndPostEntity_Id(int memberId, Long postId);
    long countByPostEntity_Id(Long postId);
}
