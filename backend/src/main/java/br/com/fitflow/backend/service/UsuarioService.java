package br.com.fitflow.backend.service;

import br.com.fitflow.backend.dto.CadastroUsuarioRequest;
import br.com.fitflow.backend.dto.UsuarioResponse;
import br.com.fitflow.backend.repository.UsuarioRepository;
import br.com.fitflow.backend.usuario.PapelUsuario;
import br.com.fitflow.backend.usuario.Usuario;
import br.com.fitflow.backend.exception.EmailJaCadastradoException;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UsuarioResponse cadastrar(CadastroUsuarioRequest request) {

        String email = request.email().trim().toLowerCase();

        if (usuarioRepository.existsByEmail(email)) {
            throw new EmailJaCadastradoException("Este e-mail já está cadastrado.");
        }

        String senhaHash = passwordEncoder.encode(request.senha());

        Usuario usuario = new Usuario(
                request.nome().trim(),
                email,
                senhaHash,
                PapelUsuario.ALUNO
        );

        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        return new UsuarioResponse(
                usuarioSalvo.getId(),
                usuarioSalvo.getNome(),
                usuarioSalvo.getEmail(),
                usuarioSalvo.getPapel(),
                usuarioSalvo.getCriadoEm()
        );
    }
}
