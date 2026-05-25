package br.com.alunoonline.api.model;

import br.com.alunoonline.api.enums.StatusMatricula;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
    name = "matricula_aluno",
    uniqueConstraints = @UniqueConstraint(columnNames = {"aluno_id", "disciplina_id"})
)
public class MatriculaAluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @ManyToOne(optional = false)
    @JoinColumn(name = "disciplina_id")
    private Disciplina disciplina;

    private Double nota1;
    private Double nota2;
    private Double media;

    @Enumerated(EnumType.STRING)
    private StatusMatricula status = StatusMatricula.MATRICULADO;

    private LocalDate dataMatricula = LocalDate.now();
}
