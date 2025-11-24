package Api_Cursos.Cursos.controller;

import Api_Cursos.Cursos.dto.AlunoDTO;
import Api_Cursos.Cursos.service.AlunoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService service;

    @PostMapping
    public ResponseEntity<?> cadastrarAluno(@Valid @RequestBody AlunoDTO dto) {
        AlunoDTO alunoCadastrado = service.cadastrarAluno(dto);
        return ResponseEntity.ok(alunoCadastrado);
    }

    @GetMapping
    public ResponseEntity<?> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        AlunoDTO alunoDTO = service.buscarPorId(id);
        return ResponseEntity.ok(alunoDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarAluno(@PathVariable Long id, @Valid @RequestBody AlunoDTO dto) {
        AlunoDTO alunoAtualizado = service.atualizarAluno(id, dto);
        return ResponseEntity.ok(alunoAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarAluno(@PathVariable Long id) {
        service.deletarAluno(id);
        return ResponseEntity.noContent().build();
    }
}
