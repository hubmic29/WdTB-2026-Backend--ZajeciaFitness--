package pl.wsb.zajeciafitness.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.zajeciafitness.reservation.entity.ClassReservation;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1ClassReservationRepositoryTest {

    @Autowired
    private ClassReservationRepository reservations;

    @Test
    @DisplayName("P1 Rezerwacje klubowicza o podanym imieniu i nazwisku")
    void p1ReservationsOfMember() {
        List<ClassReservation> found = reservations.findByMember_FullName("Anna Nowak");

        assertThat(found).hasSize(1);
    }
}