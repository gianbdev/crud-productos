package com.prueba.crudproductos.resource;

import com.prueba.crudproductos.dto.ProductoCreateDTO;
import com.prueba.crudproductos.dto.ProductoRequestDTO;
import com.prueba.crudproductos.entity.ProductoEntity;
import com.prueba.crudproductos.repository.ProductoJpaRepository;
import com.prueba.crudproductos.service.ProductoService;
import com.prueba.crudproductos.util.exception.ResourceNotFoundException;
import com.prueba.crudproductos.util.response.ApiResponser;
import com.prueba.crudproductos.util.response.PageableResponse;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductoResource implements ProductoService {
    private final ProductoJpaRepository productoJpaRepository;
    private final ModelMapper modelMapper;

    public ProductoResource(ProductoJpaRepository productoJpaRepository, ModelMapper modelMapper) {
        this.productoJpaRepository = productoJpaRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public ApiResponser saveProducto(ProductoCreateDTO productoCreateDTO) {
        ProductoEntity entity = modelMapper.map(productoCreateDTO, ProductoEntity.class);
        productoJpaRepository.save(entity);
        return new ApiResponser(true, "Producto creado correctamente");
    }

    @Override
    public ApiResponser updateProducto(Long productoId, ProductoCreateDTO productoCreateDTO) {
        ProductoEntity entity = productoJpaRepository.findById(productoId)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
        Optional.ofNullable(productoCreateDTO.getNombre())
                .filter(n -> !n.trim().isEmpty() && n.length() <= 100)
                .ifPresent(entity::setNombre);
        Optional.ofNullable(productoCreateDTO.getDescripcion())
                .filter(d -> d.length() <= 255)
                .ifPresent(entity::setDescripcion);
        if (productoCreateDTO.getCantidad() > 0) entity.setCantidad(productoCreateDTO.getCantidad());
        if (productoCreateDTO.getPrecio() != null && productoCreateDTO.getPrecio() > 0)
            entity.setPrecio(productoCreateDTO.getPrecio());
        productoJpaRepository.save(entity);
        return new ApiResponser(true, "Producto actualizado correctamente");
    }

    @Override
    public ApiResponser deleteProducto(Long productoId) {
        if (!productoJpaRepository.existsById(productoId)) {
            throw new ResourceNotFoundException("Producto no encontrado");
        }
        productoJpaRepository.deleteById(productoId);
        return new ApiResponser(true, "Producto eliminado correctamente");
    }

    @Override
    public List<ProductoRequestDTO> getProductoList() {
        return productoJpaRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProductoRequestDTO getProductoById(Long productoId) {
        ProductoEntity entity = productoJpaRepository.findById(productoId)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
        return convertToDTO(entity);
    }

    @Override
    public PageableResponse<ProductoRequestDTO> getAllProductos(int page, int rows) {
        Pageable pageable = PageRequest.of(page - 1, rows);
        Page<ProductoEntity> productoEntityPage = productoJpaRepository.findAll(pageable);
        List<ProductoRequestDTO> data = productoEntityPage.getContent()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return new PageableResponse<>(data,
                productoEntityPage.getTotalElements(),
                productoEntityPage.getTotalPages(),
                productoEntityPage.getNumber() + 1);
    }

    private ProductoRequestDTO convertToDTO(ProductoEntity entity) {
        return modelMapper.map(entity, ProductoRequestDTO.class);
    }
}
