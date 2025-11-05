package br.edu.fiec.encrypt_project.controllers;

import br.edu.fiec.encrypt_project.models.Dtos.UsuarioDTO;
import br.edu.fiec.encrypt_project.models.Usuario;
import br.edu.fiec.encrypt_project.services.UsuarioService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;



import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@RestController
@AllArgsConstructor
@RequestMapping(value="usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping(consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario create(@RequestBody UsuarioDTO usuarioDTO){
        return usuarioService.create(usuarioDTO);
    }


    @ResponseStatus(HttpStatus.OK)
    @GetMapping(produces = APPLICATION_JSON_VALUE)
    public List<Usuario> getAllUsuarios(){
        return usuarioService.getAllUsuarios();
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping(value="/{id}", produces = APPLICATION_JSON_VALUE)
    public Usuario getUsuarioById(@PathVariable Integer id){
        return usuarioService.getUsuarioById(id);
    }

}

