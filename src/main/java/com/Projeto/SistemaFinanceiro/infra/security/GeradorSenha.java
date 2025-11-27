package com.Projeto.SistemaFinanceiro.infra.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GeradorSenha {

    public static void main(String[] args) {
        String senhaPlana = "user"; // Sua senha

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String senhaCodificada = encoder.encode(senhaPlana);

        System.out.println("-------------------------------------");
        System.out.println("SENHA PLANA: " + senhaPlana);
        System.out.println("SENHA BCRYPT CODIFICADA: " + senhaCodificada);
        System.out.println("-------------------------------------");
    }
}