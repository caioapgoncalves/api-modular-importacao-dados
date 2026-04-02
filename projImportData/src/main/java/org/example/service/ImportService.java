package org.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ImportService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario importar(ImportUser dto) {
        Endereco endereco = new Endereco(
                dto.getLogradouro(),
                dto.getNumero(),
                dto.getCep(),
                dto.getBairro(),
                dto.getCidade()
        );

        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setTelefone(dto.getTelefone());
        usuario.setEndereco(endereco);

        return usuarioRepository.save(usuario);
    }
}
