package com.eam.JJO.JJH.y.DAA.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private String username;
    private String rol;
    private String status;
    private String createdAt;
    private String password;
}