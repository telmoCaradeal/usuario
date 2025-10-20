package com.javanauta.usuario.negocio.converter;

import com.javanauta.usuario.Infrastructure.entity.Endereco;
import com.javanauta.usuario.Infrastructure.entity.Telefone;
import com.javanauta.usuario.Infrastructure.entity.Usuario;
import com.javanauta.usuario.negocio.DTO.EnderecoDTO;
import com.javanauta.usuario.negocio.DTO.TelefoneDTO;
import com.javanauta.usuario.negocio.DTO.UsuarioDTO;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UsuarioConverter {

    //Metodo para converter Objeto DTO em Objeto Entity
    public Usuario paraUsuario(UsuarioDTO usuarioDTO){
        return Usuario.builder()
                .nome(usuarioDTO.getNome())
                .email(usuarioDTO.getEmail())
                .senha(usuarioDTO.getSenha())
                .endereco(listaEnderecos(usuarioDTO.getEnderecos()))
                .telefones(listaTelefones(usuarioDTO.getTelefones()))
                .build();
    }

    public List<Endereco> listaEnderecos(List<EnderecoDTO> enderecoDTO){
       return enderecoDTO.stream().map(this::paraEndereco).toList();
//        List<Endereco> enderecos = new ArrayList<>();
//        for (EnderecoDTO enderecoDTO : enderecoDTO){
//            enderecos.add(paraEndereco(enderecoDTO));
//        }
//        return enderecos;
    }

    public Endereco paraEndereco (EnderecoDTO enderecoDTO){
        return Endereco.builder()
                .rua(enderecoDTO.getRua())
                .numero(enderecoDTO.getNumero())
                .complemento(enderecoDTO.getComplemento())
                .cep(enderecoDTO.getCep())
                .cidade(enderecoDTO.getCidade())
                .estado(enderecoDTO.getEstado())
                .build();
    }

   public List<Telefone> listaTelefones(List<TelefoneDTO> telefoneDTOS){
        return telefoneDTOS.stream().map(this::paraTelefone).toList();
   }

   public Telefone paraTelefone(TelefoneDTO telefoneDTO){
        return Telefone.builder()
                .numero(telefoneDTO.getNumero())
                .ddd(telefoneDTO.getDdd())
                .build();
   }

//Metodo para converter o objeto Entity em Objeto DTO
    public UsuarioDTO paraUsuarioDTO(Usuario usuarioDTO){
        return UsuarioDTO.builder()
                .nome(usuarioDTO.getNome())
                .email(usuarioDTO.getEmail())
                .senha(usuarioDTO.getSenha())
                .enderecos(listaEnderecosDTO(usuarioDTO.getEndereco()))
                .telefones(listaTelefonesDTO(usuarioDTO.getTelefones()))
                .build();
    }

    public List<EnderecoDTO> listaEnderecosDTO(List<Endereco> enderecoDTOS){
//       return enderecoDTOS.stream().map(this::paraEndereco).toList();
        List<EnderecoDTO> enderecos = new ArrayList<>();
        for (Endereco enderecoDTO : enderecoDTOS){
            enderecos.add(paraEnderecoDTO(enderecoDTO));
        }
        return enderecos;
    }

    public EnderecoDTO paraEnderecoDTO (Endereco enderecoDTO){
        return EnderecoDTO.builder()
                .rua(enderecoDTO.getRua())
                .numero(enderecoDTO.getNumero())
                .complemento(enderecoDTO.getComplemento())
                .cep(enderecoDTO.getCep())
                .cidade(enderecoDTO.getCidade())
                .estado(enderecoDTO.getEstado())
                .build();
    }

    public List<TelefoneDTO> listaTelefonesDTO(List<Telefone> telefoneDTOS){
        return telefoneDTOS.stream().map(this::paraTelefoneDTO).toList();
    }

    public TelefoneDTO paraTelefoneDTO(Telefone telefoneDTO){
        return TelefoneDTO.builder()
                .numero(telefoneDTO.getNumero())
                .ddd(telefoneDTO.getDdd())
                .build();
    }
}
