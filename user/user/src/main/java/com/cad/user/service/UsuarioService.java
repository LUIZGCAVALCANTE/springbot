package com.cad.user.service;

import com.cad.user.dto.UsuarioDTO;
import com.cad.user.models.Usuario;
import com.cad.user.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    @Autowired
    UsuarioRepository URepository;




    //post
    @Transactional
    public UsuarioDTO usuarioDTO (UsuarioDTO user){

        Usuario Users =  new Usuario();

        Users.setNome(user.getNome());
        Users.setEmail(user.getEmail());
        Users.setIdade(user.getIdade());

        Usuario usuario = URepository.save(Users);
        return new UsuarioDTO(usuario.getNome(), usuario.getIdade(), usuario.getEmail());


    }


    //getid
    @Transactional (readOnly = true)
public UsuarioDTO findByid(long id){
        Optional<Usuario> result = URepository.findById(id);
        if (result.isEmpty()) {
            throw new RuntimeException("Usuário não encontrado" + id);
        } else {
            return new UsuarioDTO(result.get().getNome(), result.get().getIdade(), result.get().getEmail());
        }}

    //getall
@Transactional (readOnly = true)
public List<UsuarioDTO> findAll(){
        List<Usuario> list = URepository.findAll();
        List <UsuarioDTO>  listDTO = new ArrayList<>();

        for (Usuario usuario: list){
            UsuarioDTO dto = new UsuarioDTO(usuario.getNome(), usuario.getIdade(), usuario.getEmail());
            listDTO.add(dto);
        }
        return listDTO;
}

//put
@Transactional
    public UsuarioDTO update( long id,UsuarioDTO user){

        Usuario Uentity =  URepository.getReferenceById(id);
        Uentity.setNome(user.getNome());
        Uentity.setEmail(user.getEmail());
        Uentity.setIdade(user.getIdade());
        return usuarioDTO(user);

    }

// delete

    public void delete(long id){

        URepository.deleteById(id);
    }

}
