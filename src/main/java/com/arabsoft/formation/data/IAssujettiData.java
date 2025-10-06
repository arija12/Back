package com.arabsoft.formation.data;

import com.arabsoft.formation.model.declaration.Assujetti;
import com.arabsoft.formation.projection.AssujettiProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IAssujettiData extends JpaRepository<Assujetti, Long> {

    // Tous les attributs avec projection
    @Query("SELECT a.id AS id, " +
           "a.nom AS nom, " +
           "a.prenom AS prenom, " +
           "a.cin AS cin, " +
           "a.dateNaissance AS dateNaissance, " +
           "a.adresse AS adresse, " +
           "a.email AS email, " +
           "a.telephone AS telephone " +
           "FROM Assujetti a")
    List<AssujettiProjection> findAllProjected();

    @Query("SELECT a.id AS id, " +
           "a.nom AS nom, " +
           "a.prenom AS prenom, " +
           "a.cin AS cin, " +
           "a.dateNaissance AS dateNaissance, " +
           "a.adresse AS adresse, " +
           "a.email AS email, " +
           "a.telephone AS telephone " +
           "FROM Assujetti a WHERE a.id = :id")
    Optional<AssujettiProjection> findProjectedById(Long id);
}