
package br.com.fitflow.backend.dto;

import br.com.fitflow.backend.usuario.PapelUsuario;

import java.time.LocalDateTime;
import java.util.UUID;

public record UsuarioResponse(
        UUID id,
        String nome,
        String email,
        PapelUsuario papel,
        LocalDateTime criadoEm
) {}
