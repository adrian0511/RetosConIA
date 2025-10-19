package com.adrian.mindforge.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adrian.mindforge.models.Evaluation;

@Repository
public interface EvaluationRepo extends JpaRepository<Evaluation, Long> {

}
