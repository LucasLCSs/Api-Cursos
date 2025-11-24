package Api_Cursos.Cursos.dto;

import Api_Cursos.Cursos.model.Aluno;
import Api_Cursos.Cursos.model.Curso;
import Api_Cursos.Cursos.repository.SITUACAO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record MatriculaDTO(@Valid @NotNull(message = "Aluno não pode ser nulo.") Aluno aluno,
                           @Valid @NotNull(message = "Curso não pode ser nulo.") Curso curso,
                           @NotNull(message = "Campo nota não deve ser vazio.") Double notaFinal,
                           SITUACAO situacao) {
}
