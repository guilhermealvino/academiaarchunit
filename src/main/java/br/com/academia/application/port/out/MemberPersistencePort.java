package br.com.academia.application.port.out;

import br.com.academia.domain.model.Member;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MemberPersistencePort {
    Member save(Member member);
    Optional<Member> findById(UUID id);
    List<Member> findAll();
    void deleteById(UUID id);
    boolean existsById(UUID id);
}
