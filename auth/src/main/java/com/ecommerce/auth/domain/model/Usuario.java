package com.ecommerce.auth.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor

public class Usuario {
    private Long id;
    private String nombres;
    private String email;
    private String password;
    private String rol;
    private Integer edad;

}
