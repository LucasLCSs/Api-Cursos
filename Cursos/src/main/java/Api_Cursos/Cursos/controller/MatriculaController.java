package Api_Cursos.Cursos.controller;

import Api_Cursos.Cursos.dto.MatriculaDTO;
import Api_Cursos.Cursos.model.Matricula;
import Api_Cursos.Cursos.service.MatriculaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController()
@RequestMapping("/matriculas")
public class MatriculaController {

    private final MatriculaService service;

    @PostMapping
    public ResponseEntity<?> cadastrar(@Valid @RequestBody MatriculaDTO dto) {
        Matricula matricula = service.criarMatricula(dto.aluno().getId(), dto.curso().getId());
        return ResponseEntity.ok(matricula);
    }

    @GetMapping
    public ResponseEntity<?> listarMatriculas() {
        List<MatriculaDTO> listaMatriculas = service.listarTodasMatriculas();
        return ResponseEntity.ok(listaMatriculas);
    }

    @GetMapping("/{nomeAluno}")
    public ResponseEntity<?> listarMatriculasPorNome(@PathVariable String nome) {
        List<MatriculaDTO> nomeAluno = service.listarMatriculaDeUmAluno(nome);
        return ResponseEntity.ok(nomeAluno);
    }

    @GetMapping("/{nomeCurso}")
    public ResponseEntity<?> listarAlunosDeUmCurso(@PathVariable String nomeCurso) {
        List<MatriculaDTO> alunosCurso = service.listarAlunosDeUmCurso(nomeCurso);
        return ResponseEntity.ok(alunosCurso);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarNotaESituacao(@PathVariable Long id,@Valid @RequestBody MatriculaDTO dto) {
        MatriculaDTO atualizacaoAluno = service.atualizarNotaESituacao(id, dto);
        return ResponseEntity.ok(atualizacaoAluno);
    }
}
