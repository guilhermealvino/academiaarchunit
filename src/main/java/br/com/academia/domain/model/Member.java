package br.com.academia.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record Member(
    UUID id,
    String name,
    String email,
    String cpf,
    LocalDate birthDate,
    String phone,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    public Member withId(UUID id) {
        return new Member(id, name, email, cpf, birthDate, phone, createdAt, updatedAt);
    }
    
    public Member withUpdatedAt(LocalDateTime updatedAt) {
        return new Member(id, name, email, cpf, birthDate, phone, createdAt, updatedAt);
    }
}
