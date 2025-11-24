package Api_Cursos.Cursos.security;

import Api_Cursos.Cursos.exception.UsuarioNaoEncontrado;
import Api_Cursos.Cursos.model.Usuario;
import Api_Cursos.Cursos.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Usuario usuario = repository.findByUsername(username).orElseThrow(
                () -> new UsuarioNaoEncontrado("Usuario com nome " + username + " não encontrado.")
        );

        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .roles("USER")
                .build();
    }
}
