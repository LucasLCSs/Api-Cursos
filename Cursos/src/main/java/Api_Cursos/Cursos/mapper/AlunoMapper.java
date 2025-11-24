package Api_Cursos.Cursos.mapper;

import Api_Cursos.Cursos.dto.AlunoDTO;
import Api_Cursos.Cursos.model.Aluno;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AlunoMapper {

    Aluno toEntity(AlunoDTO dto);
    AlunoDTO toDTO(Aluno entity);
}
