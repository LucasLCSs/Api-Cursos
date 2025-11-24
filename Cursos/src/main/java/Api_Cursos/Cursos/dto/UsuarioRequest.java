package Api_Cursos.Cursos.dto;

import jakarta.validation.constraints.NotBlank;

public record UsuarioRequest(@NotBlank(message = "Campo username não pode ser nulo.") String username,
                             @NotBlank(message = "Campo password não pode ser nulo.") String password) {
}
