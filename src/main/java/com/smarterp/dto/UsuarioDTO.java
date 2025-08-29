package com.smarterp.dto;

import com.smarterp.model.Usuario;

import java.util.Set;

public class UsuarioDTO {
    private Long id;
    private String nome;
    private String email;
    private Set<String> roles;

    public UsuarioDTO() {}

    public UsuarioDTO(Usuario u) {
        this.id = u.getId();
        this.nome = u.getNome();
        this.email = u.getEmail();
        this.roles = u.getRoles();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Set<String> getRoles() { return roles; }
    public void setRoles(Set<String> roles) { this.roles = roles; }
}
