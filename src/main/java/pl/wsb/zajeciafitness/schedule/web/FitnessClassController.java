package pl.wsb.zajeciafitness.schedule.web;


import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.zajeciafitness.schedule.application.FitnessClassService;
import pl.wsb.zajeciafitness.schedule.dto.FitnessClassResponseDTO;
import pl.wsb.zajeciafitness.schedule.dto.NewFitnessClassRequestDTO;
import pl.wsb.zajeciafitness.schedule.repository.FitnessClassRepository;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/classes")
public class FitnessClassController {

    private final FitnessClassService service;

    public FitnessClassController(FitnessClassService service){
        this.service = service;
    }

    @GetMapping
    public List<FitnessClassResponseDTO> all(){
        return  service.all();
    }

    @GetMapping("/{id}")
    public FitnessClassResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/search")
    public List<FitnessClassResponseDTO> byRoom(@RequestParam String room){
        return service.byRoomName(room);
    }

    @PostMapping
    public ResponseEntity<FitnessClassResponseDTO> create(@Valid @RequestBody NewFitnessClassRequestDTO request){
        FitnessClassResponseDTO saved = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{report}")
    public List<FitnessClassRepository.CategoryCount> report() {
        return service.categoryReport();
    }
}
