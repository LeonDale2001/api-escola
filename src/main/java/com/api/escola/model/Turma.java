package com.api.escola.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

@Entity
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 4)
    @Pattern(regexp = "^[A-Z](?!000)\\d{3}$", message = "O código deve seguir o formato Letra + 3 dígitos (não pode ser 000)")
    private String codigo;

    @Column(nullable = false)
    private int ano;

    @Column(nullable = false)
    private String periodo;

    // Uma turma possui 1 professor
    @ManyToOne
    @JoinColumn(name = "professor_id")
    @JsonIgnoreProperties("turmas")
    private Professor professor;

    // Uma turma pode ter 0 ou N inscrições
    @OneToMany(mappedBy = "turma", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("turma")
    private List<Inscricao> inscricoes;

    // Uma turma possui 1 disciplina
    @ManyToOne
    @JoinColumn(name = "disciplina_id")
    @JsonIgnoreProperties("turmas")
    private Disciplina disciplina;
}