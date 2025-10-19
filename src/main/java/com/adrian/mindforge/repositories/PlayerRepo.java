package com.adrian.mindforge.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adrian.mindforge.models.Player;

@Repository
public interface PlayerRepo extends JpaRepository<Player, Long> {

}
