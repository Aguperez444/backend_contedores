package com.tp.contenedores.infrastructure.web.DTO.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpdateContenedorRequest {
    private Integer id;
    private double pesoToneladas;
    private double volumenLts;
}
