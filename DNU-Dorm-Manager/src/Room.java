// File: Room.java
import java.util.ArrayList;
import java.util.List;

public class Room {
    private final String id;          // Ví dụ: "A101"
    private final String building;    // Tòa: A, B, C...
    private final int floor;
    private final int capacity;
    private RoomStatus status;
    private final double roomPrice;
    private final List<Student> students;

    public Room(String id, String building, int floor, int capacity, double roomPrice) {
        this.id = id;
        this.building = building;
        this.floor = floor;
        this.capacity = capacity;
        this.roomPrice = roomPrice;
        this.status = RoomStatus.AVAILABLE;
        this.students = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getBuilding() {
        return building;
    }

    public double getRoomPrice() {
        return roomPrice;
    }

    public RoomStatus getStatus() {
        return status;
    }

    public void setStatus(RoomStatus status) {
        this.status = status;
    }

    public List<Student> getStudents() {
        return new ArrayList<>(students);
    }

    public boolean hasFreeBed() {
        return status == RoomStatus.AVAILABLE && students.size() < capacity;
    }

    public void addStudent(Student s) {
        if (!hasFreeBed()) {
            throw new IllegalStateException("Phòng không còn giường trống hoặc đang bảo trì!");
        }
        if (!students.contains(s)) {
            students.add(s);
            if (students.size() >= capacity) {
                status = RoomStatus.FULL;
            }
        }
    }

    public void removeStudent(Student s) {
        if (students.remove(s)) {
            if (status == RoomStatus.FULL && students.size() < capacity) {
                status = RoomStatus.AVAILABLE;
            }
        }
    }

    @Override
    public String toString() {
        return "Phòng " + id +
                " - Tòa " + building +
                " - Tầng " + floor +
                " - Số giường: " + capacity +
                " - Đang ở: " + students.size() +
                " - Trạng thái: " + status;
    }
}
