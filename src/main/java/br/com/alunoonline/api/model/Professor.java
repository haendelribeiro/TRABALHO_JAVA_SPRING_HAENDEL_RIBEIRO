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
@Table(name = "professor")
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome do professor e obrigatorio")
    private String nome;

    @Email(message = "Email invalido")
    @NotBlank(message = "Email do professor e obrigatorio")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Especialidade e obrigatoria")
    private String especialidade;
}
