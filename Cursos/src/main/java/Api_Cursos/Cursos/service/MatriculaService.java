package Api_Cursos.Cursos.service;

import Api_Cursos.Cursos.dto.MatriculaDTO;
import Api_Cursos.Cursos.exception.AlunoComMatricula;
import Api_Cursos.Cursos.mapper.MatriculaMapper;
import Api_Cursos.Cursos.model.Aluno;
import Api_Cursos.Cursos.model.Curso;
import Api_Cursos.Cursos.model.Matricula;
import Api_Cursos.Cursos.repository.AlunoRepository;
import Api_Cursos.Cursos.repository.CursoRepository;
import Api_Cursos.Cursos.repository.MatriculaRepository;
import Api_Cursos.Cursos.repository.SITUACAO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;
    private final MatriculaMapper mapper;

    public Matricula criarMatricula(Long alunoId, Long cursoId) {

        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        Matricula matricula = new Matricula();
        matricula.setAluno(aluno);
        matricula.setCurso(curso);

        return matriculaRepository.save(matricula);
    }

    public List<MatriculaDTO> listarTodasMatriculas() {
        return matriculaRepository.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    public List<MatriculaDTO> listarMatriculaDeUmAluno(String nomeAluno) {
        Aluno alunoPesquisa = alunoRepository.findByNome(nomeAluno);

        return matriculaRepository.findAll()
                .stream()
                .filter(aluno -> aluno.getAluno().equals(alunoPesquisa))
                .map(mapper::toDTO)
                .toList();
    }

    public List<MatriculaDTO> listarAlunosDeUmCurso(String nomeCurso) {
        return matriculaRepository.findAll()
                .stream()
                .filter(m -> m.getCurso().getNome().equalsIgnoreCase(nomeCurso))
                .map(mapper::toDTO)
                .toList();
    }

    public MatriculaDTO atualizarNotaESituacao(Long id, MatriculaDTO dto) {

        Matricula matriculaExistente = matriculaRepository.findById(id).orElseThrow(
                () -> new AlunoComMatricula("Matrícula não encontrada com o ID: " + id)
        );

        matriculaExistente.setNotaFinal(dto.notaFinal());

        if (dto.notaFinal() >= 6.0) {
            matriculaExistente.setSituacao(SITUACAO.APROVADO);
        } else {
            matriculaExistente.setSituacao(SITUACAO.REPROVADO);
        }

        Matricula matriculaAtualizada = matriculaRepository.save(matriculaExistente);
        return mapper.toDTO(matriculaAtualizada);
    }
}
