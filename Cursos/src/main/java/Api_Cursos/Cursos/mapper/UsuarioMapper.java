package Api_Cursos.Cursos.mapper;

import Api_Cursos.Cursos.dto.UsuarioDTO;
import Api_Cursos.Cursos.model.Usuario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    Usuario toEntity(UsuarioDTO dto);
    UsuarioDTO toDTO(Usuario usuario);
}
