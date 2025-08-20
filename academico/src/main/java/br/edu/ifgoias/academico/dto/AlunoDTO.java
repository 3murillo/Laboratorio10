package br.edu.ifgoias.academico.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class AlunoDTO {
    private Integer idAluno;

    @NotNull(message = "Nome do aluno é obrigatório")
    @NotBlank(message = "Nome do aluno é obrigatório")
    @Size(max = 100, message = "Nome do aluno deve ter no máximo 100 caracteres")
    private String nome;

    @NotNull(message = "Sexo é obrigatório")
    private String sexo;

    // assumindo que a entidade usa LocalDate
    @NotNull(message = "Data de nascimento é obrigatória")
    private LocalDate dt_nasc;
}
