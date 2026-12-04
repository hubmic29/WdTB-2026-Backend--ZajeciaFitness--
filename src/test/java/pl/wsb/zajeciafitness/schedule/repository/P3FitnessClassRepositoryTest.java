package pl.wsb.zajeciafitness.schedule.repository;

import org.assertj.core.groups.Tuple;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.zajeciafitness.schedule.entity.ClassCategory;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3FitnessClassRepositoryTest {

    @Autowired
    private FitnessClassRepository fitnessClasses;

    @Test
    @DisplayName("P3 Liczba zajęć fitness w podziale na kategorię")
    void p3CountClassesByCategory() {
        List<FitnessClassRepository.CategoryCount> summary = fitnessClasses.countByCategory();

        assertThat(summary).hasSize(3);
        assertThat(summary)
                .extracting(FitnessClassRepository.CategoryCount::getCategory, FitnessClassRepository.CategoryCount::getClassesCount)
                .containsExactlyInAnyOrder(
                        Tuple.tuple(ClassCategory.YOGA, 1L),
                        Tuple.tuple(ClassCategory.CARDIO, 1L),
                        Tuple.tuple(ClassCategory.PILATES, 1L)
                );
    }
}