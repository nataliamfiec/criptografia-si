package br.edu.fiec.encrypt_project.services;



import br.edu.fiec.encrypt_project.models.Dtos.UsuarioDTO;
import br.edu.fiec.encrypt_project.models.Usuario;
import br.edu.fiec.encrypt_project.respositories.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UsuarioService {

    //Injetando o repositório/banco de dados nos métodos
    private final UsuarioRepository usuarioRepository;


    public Usuario create(UsuarioDTO usuarioDto) {
        Usuario usuario = new Usuario(
                usuarioDto.getNome(),
                usuarioDto.getCpf(),
                usuarioDto.getIdade(),
                usuarioDto.getEndereco(),
                usuarioDto.getTelefone(),
                usuarioDto.getProfissao(),
                usuarioDto.getEmail(),
                usuarioDto.getSenha()
        );
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> getAllUsuarios(){
        return usuarioRepository.findAll();
    }

    public Usuario getUsuarioById(Integer id){
        return usuarioRepository.findById(id).orElse(null);
    }




}
