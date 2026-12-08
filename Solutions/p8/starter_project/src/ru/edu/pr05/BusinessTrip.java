package ru.edu.pr05;
import java.time.*;
public class BusinessTrip {
    private final String id; private final LocalDate start; private final LocalDate end; private TripStatus status=TripStatus.DRAFT; private String rejectionReason;
    public BusinessTrip(String id, LocalDate start, LocalDate end) {
        if (id == null || id.isBlank()) {throw new IllegalArgumentException("ID не может быть пустым");}
        if (start == null || end == null) {throw new IllegalArgumentException("Даты не могут быть null");} 
        if (end.isBefore(start)) {throw new IllegalArgumentException("Дата окончания не может быть раньше даты начала");}
        this.id=id; this.start=start; this.end=end;
    }
    public void submit() {
    if (status != TripStatus.DRAFT) {
        throw new IllegalStateException("Отправить можно только черновик");
    }
    status = TripStatus.SUBMITTED;
    }

    public void approve() {
        if (status != TripStatus.SUBMITTED) {
            throw new IllegalStateException("Утвердить можно только отправленную заявку");
        }
        status = TripStatus.APPROVED;
    }

    public void reject(String reason) {
        if (status != TripStatus.SUBMITTED) {
            throw new IllegalStateException("Отклонить можно только отправленную заявку");
        }

        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException("Причина отклонения обязательна");
        }

        rejectionReason = reason;
        status = TripStatus.REJECTED;
    }

    public void cancel() {
        if (status != TripStatus.DRAFT && status != TripStatus.SUBMITTED
                && status != TripStatus.APPROVED) {
            throw new IllegalStateException("Нельзя отменить командировку в текущем статусе");
        }

        status = TripStatus.CANCELLED;
    }

    public void complete(LocalDate today) {
        if (today == null) {
            throw new IllegalArgumentException("Дата не может быть null");
        }

        if (status != TripStatus.APPROVED) {
            throw new IllegalStateException("Завершить можно только утверждённую командировку");
        }

        if (today.isBefore(end)) {
            throw new IllegalStateException("Командировка ещё не закончилась");
        }

        status = TripStatus.COMPLETED;
    }

    public TripStatus getStatus() { return status; } public String getRejectionReason() { return rejectionReason; }
}
