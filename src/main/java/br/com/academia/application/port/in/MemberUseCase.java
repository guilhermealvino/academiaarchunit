package br.com.academia.application.port.in;

import br.com.academia.domain.model.Member;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MemberUseCase {
    Member createMember(Member member);
    Optional<Member> getMember(UUID id);
    List<Member> getAllMembers();
    Member updateMember(UUID id, Member member);
    void deleteMember(UUID id);
}
