package br.com.alunoonline.api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "disciplina")
public class Disciplina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome da disciplina e obrigatorio")
    private String nome;

    @NotBlank(message = "Codigo da disciplina e obrigatorio")
    @Column(unique = true)
    private String codigo;

    @NotNull(message = "Carga horaria e obrigatoria")
    @Positive(message = "Carga horaria deve ser positiva")
    private Integer cargaHoraria;

    @ManyToOne(optional = false)
    @JoinColumn(name = "professor_id")
    private Professor professor;
}
