// File: DnuDormManagerApp.java
import java.util.Scanner;

public class DnuDormManagerApp {
    public static void main(String[] args) {
        // Use try-with-resources so the Scanner is closed at the end (no resource leak warning)
        try (Scanner sc = new Scanner(System.in)) {
            DormManagerSystem system = new DormManagerSystem();

            while (true) {
                System.out.println("===== DNU DORM MANAGER =====");
                System.out.println("1. Đăng nhập");
                System.out.println("0. Thoát");
                System.out.print("Chọn: ");
                String line = sc.nextLine();
                if (line.equals("0")) {
                    System.out.println("Tạm biệt!");
                    break;
                }
                if (!line.equals("1")) {
                    System.out.println("Lựa chọn không hợp lệ.");
                    continue;
                }
                System.out.print("Tài khoản: ");
                String username = sc.nextLine();
                System.out.print("Mật khẩu: ");
                String password = sc.nextLine();

                Person user = system.login(username, password);
                if (user == null) {
                    System.out.println("Sai tài khoản hoặc mật khẩu.");
                } else if (user.getRole() == Role.STUDENT) {
                    studentMenu(system, (Student) user, sc);
                } else if (user.getRole() == Role.ADMIN) {
                    adminMenu(system, (Manager) user, sc);
                }
            }
        }
    }

    private static void studentMenu(DormManagerSystem system, Student s, Scanner sc) {
        while (true) {
            System.out.println("\n=== MENU SINH VIÊN - " + s.getName() + " ===");
            System.out.println("1. Đăng ký phòng ở");
            System.out.println("2. Xem hóa đơn hàng tháng");
            System.out.println("3. Gửi yêu cầu sửa chữa");
            System.out.println("4. Xem lịch sử yêu cầu sửa chữa");
            System.out.println("0. Đăng xuất");
            System.out.print("Chọn: ");
            String choice = sc.nextLine();
            switch (choice) {
                case "1" -> system.studentRegisterRoom(s, sc);
                case "2" -> system.showStudentInvoices(s);
                case "3" -> system.studentCreateMaintenanceRequest(s, sc);
                case "4" -> system.showStudentRequests(s);
                case "0" -> {
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    private static void adminMenu(DormManagerSystem system, Manager m, Scanner sc) {
        while (true) {
            System.out.println("\n=== MENU QUẢN LÝ - " + m.getName() + " ===");
            System.out.println("1. Phân bổ / đổi phòng cho sinh viên");
            System.out.println("2. Cập nhật tình trạng phòng");
            System.out.println("3. Tạo hóa đơn cho sinh viên");
            System.out.println("4. Ghi nhận thanh toán hóa đơn");
            System.out.println("5. Xử lý yêu cầu bảo trì");
            System.out.println("6. Thống kê & nhắc nhở thanh toán");
            System.out.println("7. Báo cáo doanh thu theo tòa nhà");
            System.out.println("8. Báo cáo doanh thu theo học kỳ");
            System.out.println("9. Xem lịch sử sử dụng dịch vụ của một sinh viên");
            System.out.println("10. Xem danh sách phòng");
            System.out.println("11. Xem danh sách sinh viên");
            System.out.println("0. Đăng xuất");
            System.out.print("Chọn: ");
            String choice = sc.nextLine();
            switch (choice) {
                case "1" -> system.adminAllocateRoom(sc);
                case "2" -> system.adminUpdateRoomStatus(sc);
                case "3" -> system.adminCreateInvoice(sc);
                case "4" -> system.adminMarkInvoicePaid(sc);
                case "5" -> system.adminProcessRequests(sc);
                case "6" -> system.adminShowPaymentStats();
                case "7" -> system.reportByBuilding();
                case "8" -> system.reportBySemester(sc);
                case "9" -> system.adminShowServiceHistoryForStudent(sc);
                case "10" -> system.adminShowAllRooms();
                case "11" -> system.adminShowAllStudents();
                case "0" -> {
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }
}
