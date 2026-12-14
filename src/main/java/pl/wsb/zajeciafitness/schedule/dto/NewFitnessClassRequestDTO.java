package pl.wsb.zajeciafitness.schedule.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import pl.wsb.zajeciafitness.schedule.entity.ClassCategory;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class NewFitnessClassRequestDTO {
    @NotBlank
    private String title;

    @NotNull
    private ClassCategory category;

    @NotNull
    @Positive
    private BigDecimal price;

    @NotNull
    private LocalDateTime startAt;

    @NotNull
    private Long roomId;


    public @NotBlank String getTitle() {
        return title;
    }

    public @NotNull ClassCategory getCategory() {
        return category;
    }

    public @NotNull @Positive BigDecimal getPrice() {
        return price;
    }

    public @NotNull LocalDateTime getStartAt() {
        return startAt;
    }

    public @NotNull Long getRoomId() {
        return roomId;
    }

    public void setTitle(@NotBlank String title) {
        this.title = title;
    }

    public void setCategory(@NotNull ClassCategory category) {
        this.category = category;
    }

    public void setPrice(@NotNull @Positive BigDecimal price) {
        this.price = price;
    }

    public void setStartAt(@NotNull LocalDateTime startAt) {
        this.startAt = startAt;
    }

    public void setRoomId(@NotNull Long roomId) {
        this.roomId = roomId;
    }
}
