package pl.wsb.zajeciafitness.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.zajeciafitness.member.entity.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {
}