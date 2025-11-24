package Api_Cursos.Cursos.service;

import Api_Cursos.Cursos.dto.AlunoDTO;
import Api_Cursos.Cursos.exception.AlunoCadastrado;
import Api_Cursos.Cursos.exception.AlunoNaoEncontrado;
import Api_Cursos.Cursos.mapper.AlunoMapper;
import Api_Cursos.Cursos.model.Aluno;
import Api_Cursos.Cursos.repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class AlunoService {

    private final AlunoRepository repository;
    private final AlunoMapper mapper;

    public AlunoDTO cadastrarAluno(AlunoDTO dto) {

        Optional<Aluno> alunoCpf = repository.findByCpf(dto.cpf());

        if (alunoCpf.isPresent()) {
            throw new AlunoCadastrado("Aluno com o CPF já cadastrado: " + dto.cpf() + " e nome: " + dto.nome());
        }

        Aluno entity = mapper.toEntity(dto);

        Aluno savedEntity = repository.save(entity);
        return mapper.toDTO(savedEntity);
    }

    public List<AlunoDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    public AlunoDTO buscarPorId(Long id) {

        Aluno AlunoId = repository.findById(id).orElseThrow(
                () -> new AlunoNaoEncontrado("Aluno não encontrado com o ID: " + id)
        );

        return mapper.toDTO(AlunoId);
    }

    public AlunoDTO atualizarAluno(Long id, AlunoDTO dto) {

        Aluno alunoExistente = repository.findById(id).orElseThrow(
                () -> new AlunoNaoEncontrado("Aluno não encontrado com o ID: " + id)
        );

        alunoExistente.setNome(dto.nome());
        alunoExistente.setCpf(dto.cpf());
        alunoExistente.setDataNascimento(dto.dataNascimento());

        Aluno alunoAtualizado = repository.save(alunoExistente);

        return mapper.toDTO(alunoAtualizado);
    }

    public void deletarAluno(Long id) {

        Aluno alunoExistente = repository.findById(id).orElseThrow(
                () -> new AlunoNaoEncontrado("Aluno não encontrado com o ID: " + id)
        );

        repository.delete(alunoExistente);
    }
}
