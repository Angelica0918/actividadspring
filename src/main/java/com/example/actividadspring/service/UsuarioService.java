package com.example.actividadspring.service;


import org.springframework.stereotype.Service;

import com.example.actividadspring.model.Usuario;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {

    private List<Usuario> usuarios = new ArrayList<>();
   
    public UsuarioService() {
        
        usuarios.add(new Usuario(1, "Angie"));
        usuarios.add(new Usuario(2, "Shanny"));
        usuarios.add(new Usuario(3, "Pedro"));
        usuarios.add(new Usuario(4, "Maria"));
        usuarios.add(new Usuario(5, "Juan"));
    }
       
    public List<Usuario> getAllUsuarios() {
        return usuarios;
    }

    public Usuario obtenerId(Integer id){
        for (Usuario usuario : usuarios){
            if (usuario.getId().equals(id)) {
                return usuario;
            }
        }
        return null;
    }


}