package com.cad.user.controller;


import com.cad.user.dto.UsuarioDTO;
import com.cad.user.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;




    //post

    @PostMapping
    public UsuarioDTO insert(@RequestBody UsuarioDTO user){
        return usuarioService.usuarioDTO(user);
    }

    //getid
    @GetMapping({"/{id}"})

    public UsuarioDTO findById(@PathVariable long id){
    return this.usuarioService.findByid(id);

    }

    //getall
    @GetMapping
    public List<UsuarioDTO> findAll(){
        return this.usuarioService.findAll();
    }

    //put
    @PutMapping("/{id}")
    public UsuarioDTO update(@PathVariable long id, @RequestBody UsuarioDTO user){
        return usuarioService.update(id, user);
    }
// delete
@DeleteMapping("/{id}")
    public void delete(@PathVariable long id){
        this.usuarioService.delete(id);

    }
}
