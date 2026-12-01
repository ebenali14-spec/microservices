package com.example.empruntmangement.repositories;

import com.example.empruntmangement.entities.LIvre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivreRepo extends JpaRepository<LIvre,Integer>
{
}
