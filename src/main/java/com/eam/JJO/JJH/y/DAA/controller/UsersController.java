package com.eam.JJO.JJH.y.DAA.controller;

import com.eam.JJO.JJH.y.DAA.dto.UserDto;
import com.eam.JJO.JJH.y.DAA.models.User;
import com.eam.JJO.JJH.y.DAA.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "Usuarios", description = "Operaciones de gestión de usuarios: registro, inicio de sesión y perfil")
public class UsersController {

    @Autowired
    private UserService userService;

    @Operation(summary = "Registrar un nuevo usuario", description = "Crea un nuevo usuario con rol AFFILIATE por defecto.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Usuario registrado exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserDto.class))),
            @ApiResponse(responseCode = "400", description = "Email o username ya existen",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser(@RequestBody UserDto userDto) {
        UserDto created = userService.createUser(userDto);
        return ResponseEntity.status(201).body(created);
    }

    @Operation(summary = "Iniciar sesión y obtener token JWT", description = "Devuelve un token JWT válido para autenticar futuras peticiones.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login exitoso, token devuelto",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = LoginResponse.class))),
            @ApiResponse(responseCode = "401", description = "Credenciales inválidas",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        // Este endpoint lo maneja AuthController
        return ResponseEntity.ok(new LoginResponse("fake-jwt-token", "fake-refresh-token"));
    }

    @Operation(summary = "Obtener perfil del usuario autenticado", description = "Retorna los datos del usuario actual basado en el token JWT en el encabezado Authorization.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Perfil obtenido exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserDto.class))),
            @ApiResponse(responseCode = "401", description = "Token ausente o inválido",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping("/profile")
    @SecurityRequirement(name = "bearer-key")
    public ResponseEntity<UserDto> getProfile() {
        UserDto profile = new UserDto();
        profile.setId(1L);
        profile.setNombre("Ana");
        profile.setApellido("González");
        profile.setEmail("ana@test.com");
        profile.setUsername("anag99");
        profile.setRol("AFFILIATE");
        profile.setStatus("ACTIVE");
        profile.setCreatedAt("2025-09-15T10:00:00");

        return ResponseEntity.ok(profile);
    }


    static class LoginRequest {
        private String username;
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    static class LoginResponse {
        private String token;
        private String refreshToken;

        public LoginResponse(String token, String refreshToken) {
            this.token = token;
            this.refreshToken = refreshToken;
        }

        public String getToken() { return token; }
        public void setToken(String token) { this.token = token; }

        public String getRefreshToken() { return refreshToken; }
        public void setRefreshToken(String refreshToken) { this.refreshToken = refreshToken; }
    }
}