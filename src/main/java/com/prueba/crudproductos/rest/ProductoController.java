package com.prueba.crudproductos.rest;

import com.prueba.crudproductos.dto.ProductoCreateDTO;
import com.prueba.crudproductos.dto.ProductoRequestDTO;
import com.prueba.crudproductos.resource.ProductoResource;
import com.prueba.crudproductos.util.response.ApiResponser;
import com.prueba.crudproductos.util.response.PageableResponse;
import com.prueba.crudproductos.util.response.ProductoResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Tag(name = "Productos")
@RestController
@RequestMapping("/v1/api/Productos")
public class ProductoController {
    private final ProductoResource productoResource;

    public ProductoController(ProductoResource productoResource) {
        this.productoResource = productoResource;
    }

    @PostMapping("/SaveProducto")
    public ApiResponser store(@Valid @RequestBody ProductoCreateDTO dto) {
        return productoResource.saveProducto(dto);
    }

    @PutMapping("/UpdateProducto/{productoId}")
    public ApiResponser updated(
            @PathVariable("productoId") Long productoId,
            @RequestBody ProductoCreateDTO dto) {
        return productoResource.updateProducto(productoId, dto);
    }

    @DeleteMapping("/DeleteProducto/{productoId}")
    public ApiResponser deleted(@PathVariable("productoId") Long productoId) {
        return productoResource.deleteProducto(productoId);
    }

    @GetMapping("/GetProductoList")
    public ResponseEntity<List<ProductoRequestDTO>> getList() {
        return ResponseEntity.ok(productoResource.getProductoList());
    }

    @GetMapping("/GetProductoById/{productoId}")
    public ProductoRequestDTO getById(@PathVariable("productoId") Long productoId) {
        return productoResource.getProductoById(productoId);
    }

    @GetMapping("/GetAllProducto")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Operación exitosa",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ProductoResponse.class)))
    })
    public PageableResponse<ProductoRequestDTO> getAllPage(
            @RequestParam(name = "Page", defaultValue = "") int page,
            @RequestParam(name = "Rows", defaultValue = "") int rows) {
        return productoResource.getAllProductos(page, rows);
    }
}
