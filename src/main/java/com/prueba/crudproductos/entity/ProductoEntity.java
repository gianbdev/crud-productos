package com.prueba.crudproductos.entity;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.*;

@Entity
@Table(name = "productos")
@AllArgsConstructor
@NoArgsConstructor
public class ProductoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prod_id", nullable = false, unique = true)
    public Long productoId;

    @NotBlank(message = "El nombre el obligatorio")
    @Size(max = 100, message = "El nombre no puede tener mas de 250 caracteres")
    @Column(nullable = false, length = 100, unique = true)
    public String nombre;

    @Size(max = 255, message = "La descripcion no puede tener mas de 255 caracteres")
    @Column(nullable = false, length = 255)
    public String descripcion;

    @Min(value = 0, message = "La cantidad no debe ser menor a 0")
    public int cantidad;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.1", inclusive = false, message = "El precio debe tener maximo 10 digitos enteros y 2 decimales")
    @Column(nullable = false, precision = 12, scale = 2)
    public Double precio;

    public Long getProductoId() {
        return productoId;
    }

    public void setProductoId(Long productoId) {
        this.productoId = productoId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }
}
