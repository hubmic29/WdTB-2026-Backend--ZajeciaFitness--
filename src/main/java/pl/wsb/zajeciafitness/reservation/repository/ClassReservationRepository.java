package pl.wsb.zajeciafitness.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.zajeciafitness.reservation.entity.ClassReservation;

import java.util.List;

public interface ClassReservationRepository extends JpaRepository<ClassReservation, Long> {

    List<ClassReservation> findByMember_FullName(String fullName);
}