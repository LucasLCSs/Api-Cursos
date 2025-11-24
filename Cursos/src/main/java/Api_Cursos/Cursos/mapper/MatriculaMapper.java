package Api_Cursos.Cursos.mapper;

import Api_Cursos.Cursos.dto.MatriculaDTO;
import Api_Cursos.Cursos.model.Matricula;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MatriculaMapper {

    Matricula toEntity(MatriculaDTO dto);
    MatriculaDTO toDTO(Matricula entity);
}
