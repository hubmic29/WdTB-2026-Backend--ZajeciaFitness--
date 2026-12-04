package pl.wsb.zajeciafitness.room.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.zajeciafitness.room.entity.TrainingRoom;

public interface TrainingRoomRepository extends JpaRepository<TrainingRoom, Long> {
}