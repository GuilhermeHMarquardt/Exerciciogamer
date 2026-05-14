package com.example.demo.controller;

import com.example.demo.model.UsuarioGamer;
import com.example.demo.service.UsuarioGamerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioGamerController {

    private final UsuarioGamerService service;


    @GetMapping
    public ResponseEntity<List<UsuarioGamer>> listar() {
        List<UsuarioGamer> usuarios = service.listar();
        return ResponseEntity.ok(usuarios);
    }


    @GetMapping("/{id}")
    public ResponseEntity<UsuarioGamer> buscarPorId(@PathVariable Long id) {
        UsuarioGamer usuario = service.buscarPorId(id);
        return ResponseEntity.ok(usuario);
    }

    @PostMapping
    public ResponseEntity<UsuarioGamer> salvar(@RequestBody UsuarioGamer usuario) {
        UsuarioGamer novoUsuario = service.salvar(usuario);
        return ResponseEntity.ok(novoUsuario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioGamer> atualizar(
            @PathVariable Long id,
            @RequestBody UsuarioGamer usuario) {
        UsuarioGamer usuarioAtualizado = service.atualizar(id, usuario);
        return ResponseEntity.ok(usuarioAtualizado);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}