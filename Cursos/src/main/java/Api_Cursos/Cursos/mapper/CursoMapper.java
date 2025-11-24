package Api_Cursos.Cursos.mapper;

import Api_Cursos.Cursos.dto.CursoDTO;
import Api_Cursos.Cursos.model.Curso;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CursoMapper {

    Curso toEntity(CursoDTO dto);
    CursoDTO toDTO(Curso entity);
}
