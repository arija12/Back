package com.arabsoft.formation.service.declaration;

import com.arabsoft.formation.dto.AssujettiDTO;
import com.arabsoft.formation.iservice.declaration.IAssujettiService;
import com.arabsoft.formation.model.declaration.Assujetti;
import com.arabsoft.formation.projection.AssujettiProjection;
import com.arabsoft.formation.data.IAssujettiData;
import com.arabsoft.formation.service.framework.GenericService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AssujettiService extends GenericService<Assujetti, IAssujettiData> implements IAssujettiService {

    private final IAssujettiData repo;

 public AssujettiService(IAssujettiData repo) {
    this.repo = repo; 
}


    @Override
    public Assujetti create(AssujettiDTO dto) {
        Assujetti assujetti = new Assujetti();
        assujetti.setNom(dto.getNom());
        assujetti.setPrenom(dto.getPrenom());
        assujetti.setCin(dto.getCin());
        assujetti.setDateNaissance(dto.getDateNaissance());
        assujetti.setLieuNaissance(dto.getLieuNaissance());
        assujetti.setDelivrance(dto.getDelivrance());
        assujetti.setLieuDelivrance(dto.getLieuDelivrance());
        assujetti.setAdresse(dto.getAdresse());
        assujetti.setEmail(dto.getEmail());
        assujetti.setTelephone(dto.getTelephone());
        return repo.save(assujetti);
    }

    @Override
    public List<AssujettiProjection> getAll() {
        return repo.findAllProjected();
    }

    @Override
    public Optional<AssujettiProjection> getById(Long id) {
        return repo.findProjectedById(id);
    }

    @Override
    public Assujetti update(Long id, AssujettiDTO dto) {
        return repo.findById(id).map(existing -> {
            existing.setNom(dto.getNom());
            existing.setPrenom(dto.getPrenom());
            existing.setCin(dto.getCin());
            existing.setDateNaissance(dto.getDateNaissance());
            existing.setLieuNaissance(dto.getLieuNaissance());
            existing.setDelivrance(dto.getDelivrance());
            existing.setLieuDelivrance(dto.getLieuDelivrance());
            existing.setAdresse(dto.getAdresse());
            existing.setEmail(dto.getEmail());
            existing.setTelephone(dto.getTelephone());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Assujetti not found with id " + id));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}