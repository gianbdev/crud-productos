package com.prueba.crudproductos.service;

import com.prueba.crudproductos.dto.ProductoCreateDTO;
import com.prueba.crudproductos.dto.ProductoRequestDTO;
import com.prueba.crudproductos.util.response.ApiResponser;
import com.prueba.crudproductos.util.response.PageableResponse;

import java.util.List;

public interface ProductoService {
    ApiResponser saveProducto(ProductoCreateDTO productoCreateDTO);

    ApiResponser updateProducto(Long productoId, ProductoCreateDTO productoCreateDTO);

    ApiResponser deleteProducto(Long productoId);

    List<ProductoRequestDTO> getProductoList();

    ProductoRequestDTO getProductoById(Long productoId);

    PageableResponse<ProductoRequestDTO> getAllProductos(int page, int rows);
}
