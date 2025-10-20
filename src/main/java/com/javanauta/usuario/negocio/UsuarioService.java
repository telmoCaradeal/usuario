package com.javanauta.usuario.negocio;

import com.javanauta.usuario.Infrastructure.entity.Usuario;
import com.javanauta.usuario.Infrastructure.repository.UsuarioRepository;
import com.javanauta.usuario.negocio.DTO.UsuarioDTO;
import com.javanauta.usuario.negocio.converter.UsuarioConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioConverter usuarioConverter;

    public UsuarioDTO salvarUsuario(UsuarioDTO usuarioDTO){
        Usuario usuario = usuarioConverter.paraUsuario(usuarioDTO);
        return usuarioConverter.paraUsuarioDTO(usuario);
    }
}
