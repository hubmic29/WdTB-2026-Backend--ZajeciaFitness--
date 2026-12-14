package pl.wsb.zajeciafitness.schedule.dto;

import pl.wsb.zajeciafitness.schedule.entity.ClassCategory;
import pl.wsb.zajeciafitness.schedule.entity.FitnessClass;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class FitnessClassResponseDTO {

    private final Long id;
    private final String title;
    private final ClassCategory category;
    private final BigDecimal price;
    private final LocalDateTime startsAt;
    private final String roomName;

    public FitnessClassResponseDTO(Long id, String title, ClassCategory category, BigDecimal price, LocalDateTime startsAt, String roomName){
        this.id = id;
        this.title = title;
        this.category = category;
        this.price = price;
        this.startsAt = startsAt;
        this.roomName = roomName;
    }

    public static FitnessClassResponseDTO from(FitnessClass fc){
        return new FitnessClassResponseDTO(
                fc.getId(),
                fc.getTitle(),
                fc.getCategory(),
                fc.getPrice(),
                fc.getStartsAt(),
                fc.getTitle()
        );
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public ClassCategory getCategory() {
        return category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public LocalDateTime getStartsAt() {
        return startsAt;
    }

    public String getRoomName() {
        return roomName;
    }
}
