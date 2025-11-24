package Api_Cursos.Cursos.controller;

import Api_Cursos.Cursos.dto.LoginResponse;
import Api_Cursos.Cursos.dto.UsuarioDTO;
import Api_Cursos.Cursos.dto.UsuarioRequest;
import Api_Cursos.Cursos.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class UsuarioController {

    private final UsuarioService service;

    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrarUsuario(@Valid @RequestBody UsuarioDTO dto) {
        UsuarioDTO cadastro = service.cadastro(dto);
        return ResponseEntity.ok(cadastro);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody UsuarioRequest request) {
        LoginResponse login = service.login(request);
        return ResponseEntity.ok(login);
    }
}
