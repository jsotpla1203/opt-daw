package com.simulacro1.simulacro1.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "pacientes")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 255, message = "El nombre debe tener como minimo tres caracteres")
    @Column(nullable = false, length = 255)
    private String nombre;

    @NotBlank(message = "El dni es obligatorio")
    @Column(unique = true, nullable = false, length = 9)
    private String dni;

    @OneToMany(mappedBy = "paciente")
    private List<Cita> citas = new ArrayList<>();

}
