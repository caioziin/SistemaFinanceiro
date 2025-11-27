package com.Projeto.SistemaFinanceiro.controller;

import com.Projeto.SistemaFinanceiro.domain.usuario.DadosCadastroUsuario;
import com.Projeto.SistemaFinanceiro.domain.usuario.DadosDetalhamentoUsuario;
import com.Projeto.SistemaFinanceiro.domain.usuario.Usuario;
import com.Projeto.SistemaFinanceiro.domain.usuario.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cadastros")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository;

    @PostMapping
    public ResponseEntity cadastrar(@RequestBody DadosCadastroUsuario dados) {

        if (repository.findByLogin(dados.login()) != null) {
            throw new RuntimeException("Usuário já cadastrado!");
        }

        var senhaCripto = new BCryptPasswordEncoder().encode(dados.senha());
        var usuario = new Usuario(dados.login(), senhaCripto);
        repository.save(usuario);

        return ResponseEntity.ok(new DadosDetalhamentoUsuario(usuario.getId(), usuario.getLogin()));
    }
}
