package com.itsqmet.modelo;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HistorialClinico {

    // Fecha y hora
    @NotNull(message = "La fecha de elaboración es obligatoria")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private String fecha_elaboracion;

    @NotNull(message = "La hora de elaboración es obligatoria")
    @DateTimeFormat(pattern = "HH:mm")
    private String hora_elaboracion;

    // Datos personales
    @NotBlank(message = "Los nombres y apellidos son obligatorios")
    @Size(min = 5, max = 100, message = "Los nombres y apellidos deben tener entre 5 y 100 caracteres")
    private String nombres_apellidos;

    @NotNull(message = "La edad es obligatoria")
    @Min(value = 0, message = "La edad no puede ser menor a 0")
    @Max(value = 120, message = "La edad no puede ser mayor a 120")
    private Integer edad;

    @NotBlank(message = "El sexo es obligatorio")
    @Pattern(regexp = "^(Masculino|Femenino|Otro)$", message = "Sexo no válido")
    private String sexo;

    // Información socio-demográfica
    @NotBlank(message = "El estado civil es obligatorio")
    @Pattern(regexp = "^(Soltero/a|Casado/a|Divorciado/a|Viudo/a|Unión libre)$",
            message = "Estado civil no válido")
    private String estado_civil;

    @NotBlank(message = "La ocupación es obligatoria")
    @Size(min = 3, max = 50, message = "La ocupación debe tener entre 3 y 50 caracteres")
    private String ocupacion;

    @NotBlank(message = "La raza es obligatoria")
    @Pattern(regexp = "^(Mestizo|Indígena|Afrodescendiente|Blanco|Otro)$",
            message = "Raza no válida")
    private String raza;

    // Ubicación
    @NotBlank(message = "El lugar de nacimiento es obligatorio")
    @Size(min = 3, max = 50, message = "El lugar de nacimiento debe tener entre 3 y 50 caracteres")
    private String lugar_nacimiento;

    @NotBlank(message = "La residencia es obligatoria")
    @Size(min = 10, max = 100, message = "La residencia debe tener entre 10 y 100 caracteres")
    private String residencia;

    @NotBlank(message = "La ciudad es obligatoria")
    @Size(min = 3, max = 30, message = "La ciudad debe tener entre 3 y 30 caracteres")
    private String ciudad;

    @NotBlank(message = "El barrio es obligatorio")
    @Size(min = 3, max = 30, message = "El barrio debe tener entre 3 y 30 caracteres")
    private String barrio;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "^[0-9]{7,10}$", message = "Teléfono no válido (7-10 dígitos)")
    private String telefono;

    // Información médica
    @NotBlank(message = "El motivo de consulta es obligatorio")
    @Size(min = 10, max = 500, message = "El motivo de consulta debe tener entre 10 y 500 caracteres")
    private String motivo_consulta;

    @NotBlank(message = "Los antecedentes son obligatorios")
    @Size(min = 10, max = 1000, message = "Los antecedentes deben tener entre 10 y 1000 caracteres")
    private String antecedentes;
}