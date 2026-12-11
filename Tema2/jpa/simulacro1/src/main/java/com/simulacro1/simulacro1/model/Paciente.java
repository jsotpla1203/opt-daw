package com.simulacro1.simulacro1.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pacientes")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, message = "Como minimo 3 caracteres")
    @Column(length = 50, nullable = false)
    private String nombre;

    @NotBlank(message = "El dni es obligatorio")
    @Column(unique = true, nullable = false, length = 9)
    private String dni;

    @OneToMany(mappedBy = "paciente")
    @JsonIgnoreProperties("paciente")
    private List<Cita> citas = new ArrayList<>();
}
