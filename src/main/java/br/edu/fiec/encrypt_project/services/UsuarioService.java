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

    //Injetando o service de criptografia para usar os métodos
    private final EncryptService encryptService;

    public Usuario create(UsuarioDTO usuarioDto) {

        try{

            String encryptedPassword = encryptService.encrypt(usuarioDto.getSenha());

            Usuario usuario = new Usuario();
            usuario.setNome(usuarioDto.getNome());
            usuario.setCpf(usuarioDto.getCpf());
            usuario.setIdade(usuarioDto.getIdade());
            usuario.setEndereco(usuario.getEndereco());
            usuario.setTelefone(usuarioDto.getTelefone());
            usuario.setProfissao(usuarioDto.getProfissao());
            usuario.setEmail(usuarioDto.getEmail());
            usuario.setSenha(encryptedPassword);

            return usuarioRepository.save(usuario);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criptografar a senha", e);
        }

    }

    public List<Usuario> getAllUsuarios(){

        List<Usuario> usuarios = usuarioRepository.findAll();

        for(Usuario u : usuarios){
            try{
                String decryptedPassword = encryptService.decrypt(u.getSenha());
                u.setSenha(decryptedPassword);
            } catch (Exception e){
                u.setSenha("ERRO AO DECRIPTOGRAFAR");
            }
        }
        return usuarios;
    }

    public Usuario getUsuarioById(Integer id){
        return usuarioRepository.findById(id).map(usuario -> {
          try {
              String decryptedPassword = encryptService.decrypt(usuario.getSenha());
              usuario.setSenha(decryptedPassword);
          } catch (Exception e) {
              usuario.setSenha("ERRO AO DECRIPTOGRAFAR");
          }
          return usuario;
        }).orElse(null);
    }




}
