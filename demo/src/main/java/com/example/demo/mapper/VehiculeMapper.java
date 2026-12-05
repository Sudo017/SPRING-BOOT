package com.example.demo.mapper;

import com.example.demo.dto.VehiculeRequestDto;
import com.example.demo.dto.VehiculeResponseDto;
import com.example.demo.dto.VehiculeResumeDto;
import com.example.demo.entity.Equipement;
import com.example.demo.entity.Vehicule;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(source = "idVehicule", target = "id")
    @Mapping(source = "agence.nom", target = "agenceNom")
    @Mapping(source = "equipements", target = "equipements")
    VehiculeResponseDto toDto(Vehicule vehicule);

    @Mapping(source = "idVehicule", target = "id")
    VehiculeResumeDto toResumeDto(Vehicule vehicule);

    List<VehiculeResumeDto> toResumeDtoList(List<Vehicule> vehicules);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    Vehicule toEntity(VehiculeRequestDto dto);

    default String toLibelle(Equipement equipement) {
        return equipement.getLibelle();
    }
}
