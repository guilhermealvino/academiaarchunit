package br.com.academia.infrastructure.adapter.out.persistence;

import br.com.academia.domain.model.Member;
import org.springframework.stereotype.Component;

@Component
public class MemberMapper {
    
    public Member toDomain(MemberEntity entity) {
        return new Member(
            entity.getId(),
            entity.getName(),
            entity.getEmail(),
            entity.getCpf(),
            entity.getBirthDate(),
            entity.getPhone(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }

    public MemberEntity toEntity(Member member) {
        return new MemberEntity(
            member.id(),
            member.name(),
            member.email(),
            member.cpf(),
            member.birthDate(),
            member.phone(),
            member.createdAt(),
            member.updatedAt()
        );
    }
}
