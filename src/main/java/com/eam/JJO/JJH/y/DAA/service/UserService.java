package com.eam.JJO.JJH.y.DAA.service;

import com.eam.JJO.JJH.y.DAA.dto.UserDto;
import com.eam.JJO.JJH.y.DAA.exception.ResourceNotFoundException;
import com.eam.JJO.JJH.y.DAA.models.Role;
import com.eam.JJO.JJH.y.DAA.models.User;
import com.eam.JJO.JJH.y.DAA.repository.RoleRepository;
import com.eam.JJO.JJH.y.DAA.repository.UserRepository;
import com.eam.JJO.JJH.y.DAA.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserDto createUser(UserDto userDto) {
        if (userRepository.findByUsername(userDto.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username ya existe");
        }
        if (userRepository.findByEmail(userDto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email ya existe");
        }

        Role role = roleRepository.findByName("AFFILIATE")
                .orElseThrow(() -> new RuntimeException("Rol AFFILIATE no encontrado"));

        User user = userMapper.toEntity(userDto);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(role);

        user = userRepository.save(user);
        return userMapper.toDto(user);
    }

    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        return userMapper.toDto(user);
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuario no encontrado");
        }
        userRepository.deleteById(id);
    }
}