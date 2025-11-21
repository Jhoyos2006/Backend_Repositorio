package com.eam.JJO.JJH.y.DAA;

import com.eam.JJO.JJH.y.DAA.dto.UserDto;
import com.eam.JJO.JJH.y.DAA.mapper.UserMapper;
import com.eam.JJO.JJH.y.DAA.models.Role;
import com.eam.JJO.JJH.y.DAA.models.User;
import com.eam.JJO.JJH.y.DAA.repository.RoleRepository;
import com.eam.JJO.JJH.y.DAA.repository.UserRepository;
import com.eam.JJO.JJH.y.DAA.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private UserMapper userMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createUser_ShouldSave_WhenValidData() {

        UserDto userDto = new UserDto();
        userDto.setUsername("anag99");
        userDto.setEmail("ana@empresa.com");
        userDto.setRol("AFFILIATE");
        userDto.setPassword("123456");


        when(userRepository.findByUsername("anag99")).thenReturn(Optional.empty());
        when(userRepository.findByEmail("ana@empresa.com")).thenReturn(Optional.empty());


        Role role = new Role();
        role.setId(1L);
        role.setName("AFFILIATE");
        when(roleRepository.findByName("AFFILIATE")).thenReturn(Optional.of(role));


        when(passwordEncoder.encode("123456")).thenReturn("encryptedPassword");


        User userEntity = new User();
        userEntity.setUsername(userDto.getUsername());
        userEntity.setEmail(userDto.getEmail());
        userEntity.setRole(role);
        userEntity.setPassword("encryptedPassword");
        when(userMapper.toEntity(userDto)).thenReturn(userEntity);


        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setUsername(userDto.getUsername());
        savedUser.setEmail(userDto.getEmail());
        savedUser.setRole(role);
        savedUser.setPassword("encryptedPassword");
        when(userRepository.save(any(User.class))).thenReturn(savedUser);


        UserDto savedDto = new UserDto();
        savedDto.setUsername(savedUser.getUsername());
        savedDto.setEmail(savedUser.getEmail());
        savedDto.setRol("AFFILIATE");
        when(userMapper.toDto(savedUser)).thenReturn(savedDto);


        UserDto result = userService.createUser(userDto);


        assertNotNull(result);
        assertEquals("anag99", result.getUsername());
        assertEquals("ana@empresa.com", result.getEmail());
        assertEquals("AFFILIATE", result.getRol());

        verify(userRepository).save(any(User.class));
        verify(roleRepository).findByName("AFFILIATE");
        verify(passwordEncoder).encode("123456");
        verify(userMapper).toEntity(userDto);
        verify(userMapper).toDto(savedUser);
    }
}
