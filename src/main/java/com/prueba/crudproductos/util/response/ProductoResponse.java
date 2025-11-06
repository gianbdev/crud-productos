package com.prueba.crudproductos.util.response;

import com.prueba.crudproductos.dto.ProductoRequestDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductoResponse {
    @Schema(description = "Lista de productos registrados")
    private List<ProductoRequestDTO> data;

    @Schema(description = "Total de productos registrados", example = "0")
    private long totalData;
}
