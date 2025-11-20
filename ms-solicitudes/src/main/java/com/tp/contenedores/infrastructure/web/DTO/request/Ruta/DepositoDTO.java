package com.tp.contenedores.infrastructure.web.DTO.request.Ruta;

import com.tp.contenedores.domain.models.Ciudad;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DepositoDTO {
    private Integer depositoId;
    private String nombre;
    private String calle;
    private String altura;
    private Ciudad ciudad;
    private Double costoEstadia;
    private GeoLocalizacionDTO localizacion;
}
