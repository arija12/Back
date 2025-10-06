package com.arabsoft.formation.iservice.declaration;

import com.arabsoft.formation.dto.AssujettiDTO;
import com.arabsoft.formation.model.declaration.Assujetti;
import com.arabsoft.formation.projection.AssujettiProjection;

import java.util.List;
import java.util.Optional;

public interface IAssujettiService {

    Assujetti create(AssujettiDTO assujetiDTO); // insert with DTO

    List<AssujettiProjection> getAll(); // list with projection

    Optional<AssujettiProjection> getById(Long id); // projection by id

    Assujetti update(Long id, AssujettiDTO assujetiDTO); // update with DTO

    void delete(Long id);
}