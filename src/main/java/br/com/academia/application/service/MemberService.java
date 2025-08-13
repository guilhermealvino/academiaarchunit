package br.com.academia.application.service;

import br.com.academia.application.port.in.MemberUseCase;
import br.com.academia.application.port.out.MemberPersistencePort;
import br.com.academia.domain.model.Member;
import br.com.academia.domain.model.exception.MemberNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class MemberService implements MemberUseCase {
    private final MemberPersistencePort memberPersistencePort;

    public MemberService(MemberPersistencePort memberPersistencePort) {
        this.memberPersistencePort = memberPersistencePort;
    }

    @Override
    public Member createMember(Member member) {
        var newMember = member.withId(UUID.randomUUID())
                            .withUpdatedAt(LocalDateTime.now());
        return memberPersistencePort.save(newMember);
    }

    @Override
    public Optional<Member> getMember(UUID id) {
        return memberPersistencePort.findById(id);
    }

    @Override
    public List<Member> getAllMembers() {
        return memberPersistencePort.findAll();
    }

    @Override
    public Member updateMember(UUID id, Member member) {
        if (!memberPersistencePort.existsById(id)) {
            throw new MemberNotFoundException(id);
        }
        var updatedMember = member.withId(id)
                                .withUpdatedAt(LocalDateTime.now());
        return memberPersistencePort.save(updatedMember);
    }

    @Override
    public void deleteMember(UUID id) {
        if (!memberPersistencePort.existsById(id)) {
            throw new MemberNotFoundException(id);
        }
        memberPersistencePort.deleteById(id);
    }
}
