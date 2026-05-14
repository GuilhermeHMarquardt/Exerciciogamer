package com.example.demo.service;

import com.example.demo.model.UsuarioGamer;
import com.example.demo.repository.UsuarioGamerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioGamerService {


    private final UsuarioGamerRepository repository;


    public List<UsuarioGamer> listar() {
        return repository.findAll();
    }


    public UsuarioGamer buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com id: " + id));
    }


    public UsuarioGamer salvar(UsuarioGamer usuario) {
        return repository.save(usuario);
    }


    public UsuarioGamer atualizar(Long id, UsuarioGamer usuarioAtualizado) {

        UsuarioGamer usuarioExistente = buscarPorId(id);


        usuarioExistente.setNickname(usuarioAtualizado.getNickname());
        usuarioExistente.setEmail(usuarioAtualizado.getEmail());
        usuarioExistente.setJogoFavorito(usuarioAtualizado.getJogoFavorito());
        usuarioExistente.setNivel(usuarioAtualizado.getNivel());


        return repository.save(usuarioExistente);
    }


    public void excluir(Long id) {

        buscarPorId(id);
        repository.deleteById(id);
    }
}