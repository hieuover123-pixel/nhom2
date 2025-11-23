// File: Invoice.java
import java.time.LocalDate;

public class Invoice {
    private final int id;
    private final Student student;
    private final Room room;
    private final int month;
    private final int year;
    private final String semester; // Ví dụ: "HK1-2024-2025"
    private final double roomFee;
    private final double electricityFee;
    private final double waterFee;
    private final double internetFee;
    private boolean paid;
    private final LocalDate dueDate;
    private LocalDate paidDate;

    public Invoice(int id, Student student, Room room,
                   int month, int year, String semester,
                   double roomFee, double electricityFee,
                   double waterFee, double internetFee,
                   LocalDate dueDate) {
        this.id = id;
        this.student = student;
        this.room = room;
        this.month = month;
        this.year = year;
        this.semester = semester;
        this.roomFee = roomFee;
        this.electricityFee = electricityFee;
        this.waterFee = waterFee;
        this.internetFee = internetFee;
        this.dueDate = dueDate;
        this.paid = false;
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

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public String getSemester() {
        return semester;
    }

    public boolean isPaid() {
        return paid;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getPaidDate() {
        return paidDate;
    }

    public double getTotal() {
        return roomFee + electricityFee + waterFee + internetFee;
    }

    public void markAsPaid(LocalDate date) {
        this.paid = true;
        this.paidDate = date;
    }

    @Override
    public String toString() {
        return "Hóa đơn #" + id +
                " - SV: " + student.getStudentCode() + " - " + student.getName() +
                " - Phòng: " + room.getId() +
                " - Tháng " + month + "/" + year +
                " - Hạn: " + dueDate +
                " - Tổng: " + getTotal() +
                " - Trạng thái: " + (paid ? "Đã thanh toán" : "Chưa thanh toán");
    }
}
