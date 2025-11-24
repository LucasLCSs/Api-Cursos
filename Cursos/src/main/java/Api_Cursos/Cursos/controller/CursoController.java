package Api_Cursos.Cursos.controller;

import Api_Cursos.Cursos.dto.CursoDTO;
import Api_Cursos.Cursos.service.CursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService service;

    @PostMapping
    public ResponseEntity<?> cadastrarCurso(@Valid @RequestBody CursoDTO dto) {
        CursoDTO cursoDTO = service.cadastrarCurso(dto);
        return ResponseEntity.ok(cursoDTO);
    }

    @GetMapping
    public ResponseEntity<?> listarCursos() {
        List<CursoDTO> listaCursos = service.listarCursos();
        return ResponseEntity.ok(listaCursos);
    }

    @GetMapping("/{nome}")
    public ResponseEntity<?> buscarCursoPorNome(@PathVariable String nome) {
        CursoDTO cursoDTO = service.buscarCursoPorNome(nome);
        return ResponseEntity.ok(cursoDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarCurso(@PathVariable Long id, @Valid @RequestBody CursoDTO dto) {
        CursoDTO cursoAtualizado = service.atualizarCurso(id, dto);
        return ResponseEntity.ok(cursoAtualizado);
    }

    @DeleteMapping("/{nome}")
    public ResponseEntity<?> deletarCurso(@PathVariable String nome) {
        service.deletarCurso(nome);
        return ResponseEntity.noContent().build();
    }
}
