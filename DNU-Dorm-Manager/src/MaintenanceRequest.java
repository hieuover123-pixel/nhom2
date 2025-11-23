// File: MaintenanceRequest.java
import java.time.LocalDateTime;

public class MaintenanceRequest {
    private final int id;
    private final Student student;
    private final Room room;
    private final String description;
    private MaintenanceStatus status;
    private final LocalDateTime createdAt;
    @SuppressWarnings("unused")
    private LocalDateTime processedAt;

    public MaintenanceRequest(int id, Student student, Room room, String description) {
        this.id = id;
        this.student = student;
        this.room = room;
        this.description = description;
        this.status = MaintenanceStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }

    public Room getRoom() {
        return room;
    }

    public MaintenanceStatus getStatus() {
        return status;
    }

    public void setStatus(MaintenanceStatus status) {
        this.status = status;
        this.processedAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "YC#" + id +
                " - SV: " + student.getStudentCode() +
                " - Phòng: " + room.getId() +
                " - Nội dung: " + description +
                " - Trạng thái: " + status +
                " - Tạo lúc: " + createdAt;
    }
}
