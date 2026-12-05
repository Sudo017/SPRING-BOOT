package com.example.demo.controller;

import com.example.demo.dto.EquipementRequestDto;
import com.example.demo.entity.Equipement;
import com.example.demo.service.IEquipementService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/equipements")
public class EquipementController {

    private final IEquipementService equipementService;

    public EquipementController(IEquipementService equipementService) {
        this.equipementService = equipementService;
    }

    @GetMapping
    public List<Equipement> getAll() {
        return equipementService.findAll();
    }

    @GetMapping("/{id}")
    public Equipement getEquipement(@PathVariable Long id) {
        return equipementService.findById(id);
    }

    @PostMapping
    public Equipement add(@Valid @RequestBody EquipementRequestDto equipement) {
        return equipementService.create(equipement.toEntity());
    }

    @PutMapping("/{id}")
    public Equipement update(@PathVariable Long id, @Valid @RequestBody EquipementRequestDto equipement) {
        return equipementService.update(id, equipement.toEntity());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        equipementService.deleteById(id);
    }
}
