package com.jcoder.agendadortarefas.infrastructure.security;


import com.jcoder.agendadortarefas.business.dto.UserDTO;
import com.jcoder.agendadortarefas.infrastructure.client.UserClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl {

    @Autowired
    private UserClient userClient;

    public UserDetails loadUserData(String email, String token) {
        UserDTO userDTO = userClient.buscaUsuarioPorEmail(email, "Bearer " + token);
        return User
                .withUsername(userDTO.getEmail()) // Define o nome de usuário como o e-mail
                .password(userDTO.getSenha()) // Define a senha do usuário
                .build(); // Constrói o objeto UserDetails
    }

}
