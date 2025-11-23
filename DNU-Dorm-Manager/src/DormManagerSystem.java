// File: DormManagerSystem.java
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class DormManagerSystem {
    private final List<Student> students;
    private final List<Manager> managers;
    private final List<Room> rooms;
    private final List<Invoice> invoices;
    private final List<MaintenanceRequest> requests;
    private int invoiceIdCounter = 1;
    private int requestIdCounter = 1;

    public DormManagerSystem() {
        students = new ArrayList<>();
        managers = new ArrayList<>();
        rooms = new ArrayList<>();
        invoices = new ArrayList<>();
        requests = new ArrayList<>();
        seedData();
    }

    // Khởi tạo dữ liệu mẫu để test nhanh
    private void seedData() {
        // 1 quản lý
        Manager admin = new Manager(1, "Nguyễn Quản Lý",
                "admin@dnu.edu.vn", "0900000000",
                "admin", "123", "QL001");
        managers.add(admin);

        // vài sinh viên
        Student s1 = new Student(1, "Nguyễn Văn A",
                "a@dnu.edu.vn", "0901111111",
                "sv1", "123", "DNU001", "CNTT");
        Student s2 = new Student(2, "Trần Thị B",
                "b@dnu.edu.vn", "0902222222",
                "sv2", "123", "DNU002", "Kinh tế");

        students.add(s1);
        students.add(s2);

        // phòng mẫu
        Room r1 = new Room("A101", "A", 1, 4, 1200000);
        Room r2 = new Room("A102", "A", 1, 4, 1200000);
        Room r3 = new Room("B201", "B", 2, 6, 1500000);

        rooms.add(r1);
        rooms.add(r2);
        rooms.add(r3);

        // xếp sẵn 1 sinh viên vào A101
        r1.addStudent(s1);

        // hóa đơn mẫu
        Invoice inv1 = new Invoice(invoiceIdCounter++, s1, r1,
                3, 2025, "HK2-2024-2025",
                r1.getRoomPrice(), 150000, 80000, 50000,
                LocalDate.of(2025, 3, 20));
        invoices.add(inv1);
    }

    // ==== Đăng nhập ====
    public Person login(String username, String password) {
        for (Manager m : managers) {
            if (m.checkLogin(username, password)) {
                return m;
            }
        }
        for (Student s : students) {
            if (s.checkLogin(username, password)) {
                return s;
            }
        }
        return null;
    }

    // ==== Hàm tiện ích tìm kiếm ====
    public Student findStudentByCode(String code) {
        for (Student s : students) {
            if (s.getStudentCode().equalsIgnoreCase(code)) {
                return s;
            }
        }
        return null;
    }

    public Room findRoomById(String id) {
        for (Room r : rooms) {
            if (r.getId().equalsIgnoreCase(id)) {
                return r;
            }
        }
        return null;
    }

    public Invoice findInvoiceById(int id) {
        for (Invoice inv : invoices) {
            if (inv.getId() == id) return inv;
        }
        return null;
    }

    public MaintenanceRequest findRequestById(int id) {
        for (MaintenanceRequest r : requests) {
            if (r.getId() == id) return r;
        }
        return null;
    }

    private Room getRoomOfStudent(Student s) {
        for (Room r : rooms) {
            if (r.getStudents().contains(s)) {
                return r;
            }
        }
        return null;
    }

    // ==== CHỨC NĂNG CHO SINH VIÊN ====

    // 1. Đăng ký phòng
    public void studentRegisterRoom(Student s, Scanner sc) {
        Room currentRoom = getRoomOfStudent(s);
        if (currentRoom != null) {
            System.out.println("Bạn đang ở phòng " + currentRoom.getId() + ". Nếu muốn đổi phòng hãy liên hệ quản lý.");
            return;
        }

        System.out.println("Danh sách phòng còn giường trống:");
        List<Room> freeRooms = new ArrayList<>();
        for (Room r : rooms) {
            if (r.hasFreeBed()) {
                freeRooms.add(r);
                System.out.println("- " + r);
            }
        }
        if (freeRooms.isEmpty()) {
            System.out.println("Hiện không còn phòng trống.");
            return;
        }
        System.out.print("Nhập mã phòng muốn đăng ký: ");
        String roomId = sc.nextLine();
        Room room = findRoomById(roomId);
        if (room == null || !room.hasFreeBed()) {
            System.out.println("Phòng không tồn tại hoặc không còn chỗ.");
            return;
        }
        try {
            room.addStudent(s);
            System.out.println("Đăng ký phòng thành công!");
        } catch (IllegalStateException ex) {
            System.out.println("Lỗi: " + ex.getMessage());
        }
    }

    // 2. Xem hóa đơn
    public void showStudentInvoices(Student s) {
        System.out.println("=== Danh sách hóa đơn của bạn ===");
        for (Invoice inv : invoices) {
            if (inv.getStudent().equals(s)) {
                System.out.println(inv);
            }
        }
    }

    // 3. Gửi yêu cầu sửa chữa
    public void studentCreateMaintenanceRequest(Student s, Scanner sc) {
        Room room = getRoomOfStudent(s);
        if (room == null) {
            System.out.println("Bạn chưa có phòng, không thể gửi yêu cầu sửa chữa.");
            return;
        }
        System.out.print("Nhập nội dung yêu cầu sửa chữa: ");
        String desc = sc.nextLine();
        MaintenanceRequest req = new MaintenanceRequest(requestIdCounter++, s, room, desc);
        requests.add(req);
        System.out.println("Đã gửi yêu cầu, mã yêu cầu: " + req.getId());
    }

    // 4. Xem lịch sử yêu cầu sửa chữa
    public void showStudentRequests(Student s) {
        System.out.println("=== Yêu cầu sửa chữa của bạn ===");
        for (MaintenanceRequest r : requests) {
            if (r.getStudent().equals(s)) {
                System.out.println(r);
            }
        }
    }

    // ==== CHỨC NĂNG CHO QUẢN LÝ (ADMIN) ====

    // 1. Phân bổ / đổi phòng cho sinh viên
    public void adminAllocateRoom(Scanner sc) {
        System.out.print("Nhập mã sinh viên: ");
        String code = sc.nextLine();
        Student s = findStudentByCode(code);
        if (s == null) {
            System.out.println("Không tìm thấy sinh viên.");
            return;
        }
        Room currentRoom = getRoomOfStudent(s);
        if (currentRoom != null) {
            System.out.println("SV đang ở phòng " + currentRoom.getId());
        }

        System.out.println("Danh sách phòng còn giường trống:");
        for (Room r : rooms) {
            if (r.hasFreeBed()) {
                System.out.println("- " + r);
            }
        }
        System.out.print("Nhập mã phòng muốn xếp: ");
        String roomId = sc.nextLine();
        Room room = findRoomById(roomId);
        if (room == null || !room.hasFreeBed()) {
            System.out.println("Phòng không tồn tại hoặc không còn chỗ.");
            return;
        }
        if (currentRoom != null) {
            currentRoom.removeStudent(s);
        }
        room.addStudent(s);
        System.out.println("Phân phòng thành công!");
    }

    // 2. Cập nhật tình trạng phòng (còn trống / đầy / đang sửa chữa)
    public void adminUpdateRoomStatus(Scanner sc) {
        System.out.println("Danh sách phòng:");
        for (Room r : rooms) {
            System.out.println("- " + r);
        }
        System.out.print("Nhập mã phòng cần cập nhật: ");
        String roomId = sc.nextLine();
        Room room = findRoomById(roomId);
        if (room == null) {
            System.out.println("Không tìm thấy phòng.");
            return;
        }
        System.out.println("Chọn trạng thái mới: 1.AVAILABLE  2.FULL  3.UNDER_MAINTENANCE");
        int c;
        try {
            c = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Lựa chọn không hợp lệ");
            return;
        }
        switch (c) {
            case 1 -> room.setStatus(RoomStatus.AVAILABLE);
            case 2 -> room.setStatus(RoomStatus.FULL);
            case 3 -> room.setStatus(RoomStatus.UNDER_MAINTENANCE);
            default -> System.out.println("Lựa chọn không hợp lệ");
        }
        System.out.println("Đã cập nhật trạng thái phòng: " + room);
    }

    // 3. Tạo hóa đơn cho sinh viên
    public void adminCreateInvoice(Scanner sc) {
        System.out.print("Nhập mã sinh viên: ");
        String code = sc.nextLine();
        Student s = findStudentByCode(code);
        if (s == null) {
            System.out.println("Không tìm thấy sinh viên.");
            return;
        }
        Room room = getRoomOfStudent(s);
        if (room == null) {
            System.out.println("Sinh viên chưa có phòng.");
            return;
        }
        int month, year;
        System.out.print("Nhập tháng: ");
        try {
            month = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Tháng không hợp lệ");
            return;
        }
        System.out.print("Nhập năm: ");
        try {
            year = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Năm không hợp lệ");
            return;
        }
        System.out.print("Nhập tên học kỳ (ví dụ HK1-2024-2025): ");
        String semester = sc.nextLine();
        System.out.print("Tiền điện: ");
        double elec = Double.parseDouble(sc.nextLine());
        System.out.print("Tiền nước: ");
        double water = Double.parseDouble(sc.nextLine());
        System.out.print("Tiền internet: ");
        double internet = Double.parseDouble(sc.nextLine());
        System.out.print("Ngày hạn thanh toán (yyyy-mm-dd): ");
        String dueStr = sc.nextLine();
        LocalDate dueDate;
        try {
            dueDate = LocalDate.parse(dueStr);
        } catch (Exception e) {
            System.out.println("Ngày không hợp lệ");
            return;
        }

        Invoice inv = new Invoice(invoiceIdCounter++, s, room,
                month, year, semester,
                room.getRoomPrice(), elec, water, internet,
                dueDate);
        invoices.add(inv);
        System.out.println("Đã tạo hóa đơn: " + inv);
    }

    // 4. Ghi nhận thanh toán
    public void adminMarkInvoicePaid(Scanner sc) {
        System.out.print("Nhập ID hóa đơn: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID không hợp lệ");
            return;
        }
        Invoice inv = findInvoiceById(id);
        if (inv == null) {
            System.out.println("Không tìm thấy hóa đơn.");
            return;
        }
        if (inv.isPaid()) {
            System.out.println("Hóa đơn đã thanh toán trước đó.");
            return;
        }
        inv.markAsPaid(LocalDate.now());
        System.out.println("Đã ghi nhận thanh toán cho hóa đơn #" + inv.getId());
    }

    // 5. Xử lý yêu cầu bảo trì
    public void adminProcessRequests(Scanner sc) {
        System.out.println("=== Danh sách yêu cầu bảo trì ===");
        for (MaintenanceRequest r : requests) {
            System.out.println(r);
        }
        System.out.print("Nhập ID yêu cầu cần cập nhật (0 để thoát): ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID không hợp lệ");
            return;
        }
        if (id == 0) return;
        MaintenanceRequest req = findRequestById(id);
        if (req == null) {
            System.out.println("Không tìm thấy yêu cầu.");
            return;
        }
        System.out.println("Chọn trạng thái: 1.PENDING  2.PROCESSING  3.DONE");
        int c;
        try {
            c = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Lựa chọn không hợp lệ");
            return;
        }
        switch (c) {
            case 1 -> req.setStatus(MaintenanceStatus.PENDING);
            case 2 -> req.setStatus(MaintenanceStatus.PROCESSING);
            case 3 -> req.setStatus(MaintenanceStatus.DONE);
            default -> System.out.println("Lựa chọn không hợp lệ");
        }
        System.out.println("Đã cập nhật: " + req);
    }

    // 6. Thống kê thanh toán + nhắc nhở hóa đơn quá hạn
    public void adminShowPaymentStats() {
        double totalPaid = 0;
        double totalUnpaid = 0;
        for (Invoice inv : invoices) {
            if (inv.isPaid()) {
                totalPaid += inv.getTotal();
            } else {
                totalUnpaid += inv.getTotal();
            }
        }
        System.out.println("=== Thống kê thanh toán ===");
        System.out.println("Tổng đã thu: " + totalPaid);
        System.out.println("Tổng chưa thu: " + totalUnpaid);

        System.out.println("\n=== Danh sách hóa đơn quá hạn cần nhắc nhở ===");
        LocalDate today = LocalDate.now();
        for (Invoice inv : invoices) {
            if (!inv.isPaid() && inv.getDueDate().isBefore(today)) {
                System.out.println(inv);
            }
        }
    }

    // 7. Báo cáo tổng hợp theo TÒA NHÀ
    public void reportByBuilding() {
        System.out.println("=== Báo cáo doanh thu theo tòa nhà ===");
        Map<String, Double> totalByBuilding = new HashMap<>();
        for (Invoice inv : invoices) {
            String building = inv.getRoom().getBuilding();
            double total = inv.getTotal();
            totalByBuilding.put(building,
                    totalByBuilding.getOrDefault(building, 0.0) + total);
        }
        for (String b : totalByBuilding.keySet()) {
            System.out.println("Tòa " + b + " - Tổng tiền: " + totalByBuilding.get(b));
        }
    }

    // 8. Báo cáo tổng hợp theo HỌC KỲ
    public void reportBySemester(Scanner sc) {
        System.out.print("Nhập tên học kỳ cần báo cáo (ví dụ HK1-2024-2025): ");
        String semester = sc.nextLine();
        double total = 0;
        int count = 0;
        for (Invoice inv : invoices) {
            if (inv.getSemester().equalsIgnoreCase(semester)) {
                total += inv.getTotal();
                count++;
            }
        }
        System.out.println("=== Báo cáo học kỳ " + semester + " ===");
        System.out.println("Số hóa đơn: " + count);
        System.out.println("Tổng doanh thu: " + total);
    }

    // 9. Lịch sử sử dụng dịch vụ của 1 sinh viên (dựa trên hóa đơn)
    public void adminShowServiceHistoryForStudent(Scanner sc) {
        System.out.print("Nhập mã sinh viên: ");
        String code = sc.nextLine();
        Student s = findStudentByCode(code);
        if (s == null) {
            System.out.println("Không tìm thấy sinh viên.");
            return;
        }
        System.out.println("=== Lịch sử sử dụng dịch vụ của " + s + " ===");
        for (Invoice inv : invoices) {
            if (inv.getStudent().equals(s)) {
                System.out.println(inv);
            }
        }
    }

    // 10. Xem danh sách phòng
    public void adminShowAllRooms() {
        System.out.println("=== Danh sách phòng ===");
        for (Room r : rooms) {
            System.out.println(r);
        }
    }

    // 11. Xem danh sách sinh viên nội trú
    public void adminShowAllStudents() {
        System.out.println("=== Danh sách sinh viên nội trú ===");
        for (Student s : students) {
            Room room = getRoomOfStudent(s);
            String roomId = (room != null) ? room.getId() : "Chưa có phòng";
            System.out.println(s + " - Phòng: " + roomId);
        }
    }
}
