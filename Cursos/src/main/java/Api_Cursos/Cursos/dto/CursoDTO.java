package Api_Cursos.Cursos.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CursoDTO(@NotBlank(message = "Nome do curso não pode ser nulo") String nome,
                       @NotBlank(message = "Descrição do curso não pode ser nulo") String descricao,
                       @Min(value = 10, message = "A carga horária deve ser de pelo menos 10 horas.") Integer cargaHoraria) {
}
