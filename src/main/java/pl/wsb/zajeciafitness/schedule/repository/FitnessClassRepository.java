package pl.wsb.zajeciafitness.schedule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.zajeciafitness.schedule.entity.ClassCategory;
import pl.wsb.zajeciafitness.schedule.entity.FitnessClass;

import java.util.List;

public interface FitnessClassRepository extends JpaRepository<FitnessClass, Long> {

    @Query("select fc from FitnessClass fc join fc.room r where r.name = :roomName")
    List<FitnessClass> findByRoomName(@Param("roomName") String roomName);

    @Query("select fc.category as category, count(fc) as classesCount from FitnessClass fc group by fc.category")
    List<CategoryCount> countByCategory();

    interface CategoryCount {
        ClassCategory getCategory();
        long getClassesCount();
    }
}