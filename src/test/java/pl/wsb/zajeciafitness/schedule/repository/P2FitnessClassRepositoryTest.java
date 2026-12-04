package pl.wsb.zajeciafitness.schedule.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.zajeciafitness.schedule.entity.FitnessClass;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2FitnessClassRepositoryTest {

    @Autowired
    private FitnessClassRepository fitnessClasses;

    @Test
    @DisplayName("P2 Zajęcia fitness odbywające się w podanej sali")
    void p2ClassesInRoom() {
        List<FitnessClass> found = fitnessClasses.findByRoomName("Sala Jogi");

        assertThat(found).hasSize(2);
    }
}