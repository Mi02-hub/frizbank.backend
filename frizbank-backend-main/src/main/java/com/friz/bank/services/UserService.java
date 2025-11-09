package com.friz.bank.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.friz.bank.dtos.UserDTO;
import com.friz.bank.exceptions.ResourceNotFoundException;
import com.friz.bank.models.User;
import com.friz.bank.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public UserDTO criarUsuario(UserDTO userDTO) {
        validarDadosUsuario(userDTO);
        
        if (userRepository.findByEmail(userDTO.getEmail()) != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email já cadastrado");
        }
        
        String senhaCriptografada = passwordEncoder.encode(userDTO.getPassword());
        User user = new User(userDTO.getName(), userDTO.getEmail(), senhaCriptografada);
        
        try {
            user = userRepository.save(user);
            return new UserDTO(user);
        } catch (Exception e) {
            throw new ResponseStatusException(
                HttpStatus.INTERNAL_SERVER_ERROR, 
                "Erro ao criar usuário: " + e.getMessage()
            );
        }
    }

    @Transactional
    public UserDTO atualizarUsuario(Long id, UserDTO userDTO) {
        validarDadosUsuario(userDTO);
        
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com o ID: " + id));
        
        // Verifica se o email já está em uso por outro usuário
        User usuarioComEmail = userRepository.findByEmail(userDTO.getEmail());
        if (usuarioComEmail != null && !usuarioComEmail.getId().equals(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email já está em uso por outro usuário");
        }
        
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        
        // Atualiza a senha apenas se uma nova senha for fornecida
        if (userDTO.getPassword() != null && !userDTO.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        }
        
        try {
            user = userRepository.save(user);
            return new UserDTO(user);
        } catch (Exception e) {
            throw new ResponseStatusException(
                HttpStatus.INTERNAL_SERVER_ERROR, 
                "Erro ao atualizar usuário: " + e.getMessage()
            );
        }
    }

    @Transactional
    public void deletarUsuario(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuário não encontrado com o ID: " + id);
        }
        
        try {
            userRepository.deleteById(id);
        } catch (Exception e) {
            throw new ResponseStatusException(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Erro ao deletar usuário: " + e.getMessage()
            );
        }
    }
    
    private void validarDadosUsuario(UserDTO userDTO) {
        if (userDTO.getName() == null || userDTO.getName().trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O nome é obrigatório");
        }
        
        if (userDTO.getEmail() == null || userDTO.getEmail().trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O email é obrigatório");
        }
        
        // Validação simples de email
        if (!userDTO.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email inválido");
        }
        
        // Validação de senha (mínimo 6 caracteres)
        if (userDTO.getPassword() == null || userDTO.getPassword().length() < 6) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, 
                "A senha deve ter no mínimo 6 caracteres"
            );
        }
    }
}