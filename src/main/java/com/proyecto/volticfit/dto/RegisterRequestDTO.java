package com.proyecto.volticfit.dto;

import jakarta.annotation.Nonnull;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data
public class RegisterRequestDTO {
    
    @Nonnull(message = "El campo no puede ser nulo")
    @NotBlank(message = "El campo es obligatorio")
    private String nombres;

    @Nonnull(message = "El campo no puede ser nulo")
    @NotBlank(message = "El campo es obligatorio")
    private String apellidos;

    @NotNull(message = "El campo no puede ser nulo")
    @NotBlank(message = "El campo es obligatorio")
    @Email(message = "El correo no es válido")
    private String correo;

    @NotNull(message = "El campo no puede ser nulo")
    @NotBlank(message = "El campo es obligatorio")
    @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    private String contrasena;

}
