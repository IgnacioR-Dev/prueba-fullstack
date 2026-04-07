package com.api.pedidos.model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pedido {
    private int id;

    @NotBlank(message = "El cliente es obligatorio.")
    private String cliente; //En la practica toda la informacion del cliente deberia traerse de otro microservicio, para simplificar solo puse un String cliente para asociar a alguien.

    private boolean isActivo; 

    @Min(value = 0, message="El monto total no puede ser negativo.")
    private Double monto_total;

    @DateTimeFormat
    private LocalDate fecha_pedido;


    @NotBlank(message = "La categoria es obligatoria.")
    @Size(min = 2, max = 50, message = "La categoria debe contener entre 3 y 50 caracteres.")
    private String categoria;

}
