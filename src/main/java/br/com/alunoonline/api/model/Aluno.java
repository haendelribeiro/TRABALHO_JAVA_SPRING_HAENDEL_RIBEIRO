package br.com.alunoonline.api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "aluno")
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome do aluno e obrigatorio")
    private String nome;

    @NotBlank(message = "CPF do aluno e obrigatorio")
    @Column(unique = true)
    private String cpf;

    @Email(message = "Email invalido")
    @NotBlank(message = "Email do aluno e obrigatorio")
    @Column(unique = true)
    private String email;
}
