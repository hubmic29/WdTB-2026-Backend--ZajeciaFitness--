package pl.wsb.zajeciafitness.schedule.application;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pl.wsb.zajeciafitness.room.entity.TrainingRoom;
import pl.wsb.zajeciafitness.room.repository.TrainingRoomRepository;
import pl.wsb.zajeciafitness.schedule.dto.FitnessClassResponseDTO;
import pl.wsb.zajeciafitness.schedule.dto.NewFitnessClassRequestDTO;
import pl.wsb.zajeciafitness.schedule.entity.FitnessClass;
import pl.wsb.zajeciafitness.schedule.repository.FitnessClassRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class FitnessClassService {

    private final FitnessClassRepository fitnessClasses;
    private final TrainingRoomRepository rooms;

    public FitnessClassService(FitnessClassRepository fitnessClasses, TrainingRoomRepository rooms){
        this.fitnessClasses = fitnessClasses;
        this.rooms = rooms;
    }

    public List<FitnessClassResponseDTO> all() {
        return fitnessClasses.findAll().stream().map(FitnessClassResponseDTO::from).toList();
    }

    public FitnessClassResponseDTO byId(Long id){
        return FitnessClassResponseDTO.from(find(id));
    }
    public List<FitnessClassResponseDTO> byRoomName(String roomName){
        return fitnessClasses.findByRoomName(roomName).stream().map(FitnessClassResponseDTO::from).toList();
    }

    public List<FitnessClassRepository.CategoryCount> categoryReport(){
        return fitnessClasses.countByCategory();
    }

    @Transactional
    public FitnessClassResponseDTO create(NewFitnessClassRequestDTO request){
        TrainingRoom room = rooms.findById(request.getRoomId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Brak sali o id: "+ request.getRoomId()));
        FitnessClass saved = fitnessClasses.save(new FitnessClass(
                request.getTitle(),
                request.getCategory(),
                request.getPrice(),
                request.getStartAt(),
                room
        ));
        return FitnessClassResponseDTO.from(saved);
    }

    @Transactional
    public void delete(Long id) {
        fitnessClasses.delete(find(id));
    }

    private FitnessClass find(Long id) {
        return fitnessClasses.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "nie znaleziono zajec o id: " + id));
    }
}
