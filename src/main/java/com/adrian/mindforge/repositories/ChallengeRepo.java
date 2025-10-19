package com.adrian.mindforge.repositories;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.adrian.mindforge.models.Challenge;

@Repository
public interface ChallengeRepo extends JpaRepository<Challenge, Long> {

    @Query("SELECT c.topic FROM Challenge c ORDER BY c.createdAt DESC")
    List<String> findUltimosTitulos(Pageable pageable);
}
