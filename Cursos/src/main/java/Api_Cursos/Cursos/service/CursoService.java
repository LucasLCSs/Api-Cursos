package Api_Cursos.Cursos.service;

import Api_Cursos.Cursos.dto.CursoDTO;
import Api_Cursos.Cursos.exception.CursoCadastrado;
import Api_Cursos.Cursos.exception.CursoNaoEncontrado;
import Api_Cursos.Cursos.mapper.CursoMapper;
import Api_Cursos.Cursos.model.Curso;
import Api_Cursos.Cursos.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CursoService {

    private final CursoRepository repository;
    private final CursoMapper mapper;

    public CursoDTO cadastrarCurso(CursoDTO dto) {

        if (repository.findByNome(dto.nome()).isPresent()) {
            throw new CursoCadastrado("Curso já cadastrado!");
        }
        Curso entity = mapper.toEntity(dto);
        Curso save = repository.save(entity);
        return mapper.toDTO(save);
    }

    public List<CursoDTO> listarCursos() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    public CursoDTO buscarCursoPorNome(String nome) {

        Curso curso = repository.findByNome(nome).orElseThrow(
                () -> new CursoNaoEncontrado("Curso não encontrado com o nome: " + nome)
        );

        return mapper.toDTO(curso);
    }

    public CursoDTO atualizarCurso(Long id, CursoDTO dto) {

        Curso curso = repository.findById(id).orElseThrow(
                () -> new CursoNaoEncontrado("Curso não encontrado com o ID: " + id)
        );

        Curso entity = mapper.toEntity(dto);

        entity.setNome(dto.nome());
        entity.setDescricao(dto.descricao());
        entity.setCargaHoraria(dto.cargaHoraria());

        Curso save = repository.save(entity);

        return mapper.toDTO(save);
    }

    public void deletarCurso(String nome) {
        Curso curso = repository.findByNome(nome).orElseThrow(
                () -> new CursoNaoEncontrado("Curso não encontrado com o nome: " + nome)
        );

        repository.delete(curso);
    }
}
