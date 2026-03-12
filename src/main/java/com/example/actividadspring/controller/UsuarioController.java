package com.example.actividadspring.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.actividadspring.model.Usuario;
import com.example.actividadspring.service.UsuarioService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/usuarios")

public class UsuarioController {
    
   @Autowired
   private UsuarioService usuarioService;

   @GetMapping
   public List<Usuario> getAllUsuarios() {
       return usuarioService.getAllUsuarios();
   }

   @GetMapping("/{id}")
   public Usuario getUsuarioById(@PathVariable Integer id) {
       return usuarioService.obtenerId(id);
   }
}