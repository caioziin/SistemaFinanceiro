package com.Projeto.SistemaFinanceiro.domain.usuario;

import com.Projeto.SistemaFinanceiro.domain.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service // Indica que esta é uma classe de Serviço e um Bean do Spring
public class AutenticacaoService implements UserDetailsService {

    @Autowired
    private UsuarioRepository repository; // Seu repositório JPA para Usuario

    /**
     * Método obrigatório da interface UserDetailsService.
     * O Spring Security o chama quando o AuthenticationManager tenta autenticar um usuário.
     */
    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        // O Spring espera que você use o login para buscar o usuário no banco de dados.
        // O método findByLogin deve ser definido no seu UsuarioRepository.
        UserDetails usuario = repository.findByLogin(login);

        if (usuario == null) {
            throw new UsernameNotFoundException("Usuário não encontrado: " + login);
        }

        return usuario;
    }
}