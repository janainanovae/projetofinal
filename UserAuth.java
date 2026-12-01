package com.logitrack.authservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "auth_service_records")
public class UserAuth {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String referencia;
    private String status;

    public UserAuth() {}

    public UserAuth(String referencia, String status) {
        this.referencia = referencia;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getReferencia() { return referencia; }
    public void setReferencia(String referencia) { this.referencia = referencia; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
