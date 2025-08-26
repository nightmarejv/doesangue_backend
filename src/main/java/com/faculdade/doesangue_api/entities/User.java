package com.faculdade.doesangue_api.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name="USERS")

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_USER")
    private Long idUser;

    @Column(name = "FULL_NAME")
    private String fullName;

    @Column(name = "CPF")
    private String cpf;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "SENHA_HASH")
    private String senhaHash;

    @Column(name = "REGISTRO_PROFISSIONAL")
    private String registroProfissional;

    @Column(name = "CONSELHO_CLASSE")
    private String conselhoClasse;

    @Column(name = "UF_REGISTRO")
    private String ufRegistro;

    @Column(name = "TELEFONE_PRINCIPAL")
    private String telefonePrincipal;

    @Column(name = "TELEFONE_SECUNDARIO")
    private String telefoneSecundario;

    @Column(name = "LOGRADOURO")
    private String logradouro;

    @Column(name = "NUMERO")
    private String numero;

    @Column(name = "COMPLEMENTO")
    private String complemento;

    @Column(name = "BAIRRO")
    private String bairro;

    @Column(name ="CIDADE")
    private String cidade;

    @Column(name = "ESTADO")
    private String estado;

    @Column(name = "CEP")
    private String cep;

    @Column(name = "LAST_LOGIN")
    private LocalDateTime lastLogin;

    @Column(name = "CREATED_AT")
    private LocalDateTime creatAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_HEMOCENTRO_PRINCIPAL")
    private Hemocentro hemocentro;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ID_ROLE")
    private UserRole userRole;

}
