package Api_Cursos.Cursos.dto;

import Api_Cursos.Cursos.model.Curso;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record AlunoDTO(@NotBlank(message = "Nome não pode ser nulo.") String nome,
                       @Email(message = "E-mail inválido.") String email,
                       @NotNull(message = "Data de nascimento não pode ser nula.") LocalDate dataNascimento,
                       String cpf,
                       @NotNull(message = "Curso não pode ser nulo.") Curso curso) {
}
