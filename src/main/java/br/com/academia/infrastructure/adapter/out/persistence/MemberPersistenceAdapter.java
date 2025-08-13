package br.com.academia.infrastructure.adapter.out.persistence;

import br.com.academia.application.port.out.MemberPersistencePort;
import br.com.academia.domain.model.Member;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class MemberPersistenceAdapter implements MemberPersistencePort {
    
    private final MemberRepository memberRepository;
    private final MemberMapper memberMapper;

    public MemberPersistenceAdapter(MemberRepository memberRepository, MemberMapper memberMapper) {
        this.memberRepository = memberRepository;
        this.memberMapper = memberMapper;
    }

    @Override
    public Member save(Member member) {
        MemberEntity entity = memberMapper.toEntity(member);
        MemberEntity savedEntity = memberRepository.save(entity);
        return memberMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Member> findById(UUID id) {
        return memberRepository.findById(id)
                .map(memberMapper::toDomain);
    }

    @Override
    public List<Member> findAll() {
        return memberRepository.findAll().stream()
                .map(memberMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(UUID id) {
        memberRepository.deleteById(id);
    }

    @Override
    public boolean existsById(UUID id) {
        return memberRepository.existsById(id);
    }
}
