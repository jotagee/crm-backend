package com.projetocrm.crm_backend.auth;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_users")
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    @Column (name = "nome_completo", nullable = false, length = 50)
    private String name;
    private String email;
    private long password;
    private String role;

    public User() {
    }

    public User(long id, String name, long password, String email, String role) {
        Id = id;
        this.name = name;
        this.password = password;
        this.email = email;
        this.role = role;
    }
}
