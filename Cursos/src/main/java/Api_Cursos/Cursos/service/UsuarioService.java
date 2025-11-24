package Api_Cursos.Cursos.service;

import Api_Cursos.Cursos.dto.LoginResponse;
import Api_Cursos.Cursos.dto.UsuarioDTO;
import Api_Cursos.Cursos.dto.UsuarioRequest;
import Api_Cursos.Cursos.exception.UsuarioJaCadastrado;
import Api_Cursos.Cursos.exception.UsuarioNaoEncontrado;
import Api_Cursos.Cursos.mapper.UsuarioMapper;
import Api_Cursos.Cursos.model.Usuario;
import Api_Cursos.Cursos.repository.UsuarioRepository;
import Api_Cursos.Cursos.security.JwtTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;
    private final UsuarioMapper mapper;
    private final JwtTokenService jwtTokenService;

    public UsuarioDTO cadastro(UsuarioDTO dto) {

        if (repository.findByUsername(dto.username()).isPresent()) {
            throw new UsuarioJaCadastrado("Usuário já cadastrado.");
        }

        Usuario entity = mapper.toEntity(dto);
        String senhaCriptografada = encoder.encode(dto.password());
        entity.setPassword(senhaCriptografada);

        Usuario save = repository.save(entity);
        return mapper.toDTO(save);
    }

    public LoginResponse login(UsuarioRequest request) {

        Usuario usuario = repository.findByUsername(request.username())
                .orElseThrow(() -> new UsuarioNaoEncontrado("Credenciais inválidas."));

        if (!encoder.matches(request.password(), usuario.getPassword())) {
            throw new UsuarioNaoEncontrado("Credenciais inválidas.");
        }

        String token = jwtTokenService.gerarToken(usuario.getUsername());

        return new LoginResponse(
                usuario.getUsername(),
                usuario.getEmail(),
                token
        );
    }
}
