package com.arabsoft.formation.controller.declaration;

import com.arabsoft.formation.dto.AssujettiDTO;
import com.arabsoft.formation.iservice.declaration.IAssujettiService;
import com.arabsoft.formation.model.declaration.Assujetti;
import com.arabsoft.formation.projection.AssujettiProjection;
import com.arabsoft.formation.model.framework.ObjetRetour; // Make sure you have this class
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/assujetti")
@CrossOrigin(origins = "http://localhost:4200")
public class AssujettiController {

    private final IAssujettiService service;

    public AssujettiController(IAssujettiService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ObjetRetour> create(@RequestBody AssujettiDTO dto) {
        try {
            Assujetti created = service.create(dto);
            return new ResponseEntity<>(new ObjetRetour(created), HttpStatus.CREATED);
        } catch (Exception ex) {
            return new ResponseEntity<>(new ObjetRetour("ASJ001", ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<ObjetRetour> getAll() {
        try {
            List<AssujettiProjection> list = service.getAll();
            return new ResponseEntity<>(new ObjetRetour(list), HttpStatus.OK);
        } catch (Exception ex) {
            return new ResponseEntity<>(new ObjetRetour("ASJ002", ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ObjetRetour> getById(@PathVariable Long id) {
        try {
            Optional<AssujettiProjection> assujetti = service.getById(id);
            if (assujetti.isPresent()) {
                return new ResponseEntity<>(new ObjetRetour(assujetti.get()), HttpStatus.OK);
            } else {
                return new ResponseEntity<>(new ObjetRetour("ASJ003", "Assujetti not found with id " + id), HttpStatus.NOT_FOUND);
            }
        } catch (Exception ex) {
            return new ResponseEntity<>(new ObjetRetour("ASJ004", ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ObjetRetour> update(@PathVariable Long id, @RequestBody AssujettiDTO dto) {
        try {
            Assujetti updated = service.update(id, dto);
            return new ResponseEntity<>(new ObjetRetour(updated), HttpStatus.OK);
        } catch (RuntimeException ex) {
            return new ResponseEntity<>(new ObjetRetour("ASJ005", "Assujetti not found with id " + id), HttpStatus.NOT_FOUND);
        } catch (Exception ex) {
            return new ResponseEntity<>(new ObjetRetour("ASJ006", ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ObjetRetour> delete(@PathVariable Long id) {
        try {
            service.delete(id);
            return new ResponseEntity<>(new ObjetRetour("Assujetti deleted successfully"), HttpStatus.NO_CONTENT);
        } catch (RuntimeException ex) {
            return new ResponseEntity<>(new ObjetRetour("ASJ007", "Assujetti not found with id " + id), HttpStatus.NOT_FOUND);
        } catch (Exception ex) {
            return new ResponseEntity<>(new ObjetRetour("ASJ008", ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}