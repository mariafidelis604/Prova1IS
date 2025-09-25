package com.fiec.prova1Integracao.features.user.repositories;

import com.fiec.prova1Integracao.features.user.models.Guest;
import com.fiec.prova1Integracao.features.user.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Guest, String> {
    Optional<Guest> findByUser(User user);
}
