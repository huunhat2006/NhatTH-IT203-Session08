import java.util.Scanner;

public class SS08Miniproject {

    // ===================== CLASS STUDENT =====================
    static class Student {
        private String id;
        private String name;
        private int age;
        private String gender;
        private double math;
        private double physics;
        private double chemistry;
        private double avg;
        private String rank;

        public Student(String id, String name, int age, String gender,
                       double math, double physics, double chemistry) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.gender = gender;
            this.math = math;
            this.physics = physics;
            this.chemistry = chemistry;
            calculate();
        }

        public void calculate() {
            avg = (math + physics + chemistry) / 3;
            if (avg >= 8.0 && math >= 6.5 && physics >= 6.5 && chemistry >= 6.5)
                rank = "Giỏi";
            else if (avg >= 6.5 && math >= 5 && physics >= 5 && chemistry >= 5)
                rank = "Khá";
            else if (avg >= 5.0 && math >= 3.5 && physics >= 3.5 && chemistry >= 3.5)
                rank = "Trung bình";
            else
                rank = "Yếu";
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public double getAvg() { return avg; }
        public String getRank() { return rank; }

        public void setName(String name) { this.name = name; }
        public void setAge(int age) { this.age = age; }
        public void setScores(double math, double physics, double chemistry) {
            this.math = math;
            this.physics = physics;
            this.chemistry = chemistry;
            calculate();
        }

        public void display() {
            System.out.printf("%-10s %-20s %-5d %-6s %-6.2f %-12s\n",
                    id, name, age, gender, avg, rank);
        }
    }

    // ===================== MAIN PROGRAM =====================
    static Scanner sc = new Scanner(System.in);
    static Student[] students = new Student[100];
    static int count = 0;

    public static void main(String[] args) {
        int choice;
        do {
            menu();
            choice = inputInt("Chọn chức năng: ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> showAll();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> calcStudent();
                case 7 -> sortMenu();
                case 8 -> statistics();
                case 9 -> System.out.println("Thoát chương trình!");
                default -> System.out.println("❌ Lựa chọn không hợp lệ!");
            }
        } while (choice != 9);
    }

    // ===================== MENU =====================
    static void menu() {
        System.out.println("\n===== QUẢN LÝ SINH VIÊN =====");
        System.out.println("1. Thêm sinh viên mới");
        System.out.println("2. Hiển thị tất cả sinh viên");
        System.out.println("3. Tìm kiếm sinh viên");
        System.out.println("4. Cập nhật thông tin sinh viên");
        System.out.println("5. Xóa sinh viên");
        System.out.println("6. Tính điểm trung bình và xếp loại");
        System.out.println("7. Sắp xếp sinh viên");
        System.out.println("8. Thống kê");
        System.out.println("9. Thoát");
    }

    // ===================== FR1 =====================
    static void addStudent() {
        String id;
        while (true) {
            id = input("Mã SV: ");
            if (findById(id) == -1) break;
            System.out.println("❌ Mã SV đã tồn tại!");
        }

        String name = input("Họ tên: ");
        int age;
        do {
            age = inputInt("Tuổi (18-30): ");
        } while (age < 18 || age > 30);

        String gender = input("Giới tính: ");
        double math = inputScore("Điểm Toán: ");
        double physics = inputScore("Điểm Lý: ");
        double chemistry = inputScore("Điểm Hóa: ");

        students[count++] = new Student(id, name, age, gender, math, physics, chemistry);
        System.out.println("✅ Thêm sinh viên thành công!");
    }

    // ===================== FR2 =====================
    static void showAll() {
        if (count == 0) {
            System.out.println("Danh sách trống!");
            return;
        }
        System.out.printf("%-10s %-20s %-5s %-6s %-6s %-12s\n",
                "Mã SV", "Họ tên", "Tuổi", "GT", "ĐTB", "Xếp loại");
        for (int i = 0; i < count; i++)
            students[i].display();
    }

    // ===================== FR3 =====================
    static void searchStudent() {
        String key = input("Nhập mã hoặc tên: ").toLowerCase();
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equalsIgnoreCase(key) ||
                    students[i].getName().toLowerCase().contains(key)) {
                students[i].display();
                found = true;
            }
        }
        if (!found) System.out.println("❌ Không tìm thấy!");
    }

    // ===================== FR4 =====================
    static void updateStudent() {
        String id = input("Nhập mã SV cần cập nhật: ");
        int idx = findById(id);
        if (idx == -1) {
            System.out.println("❌ Không tìm thấy!");
            return;
        }

        String name = input("Tên mới: ");
        int age = inputInt("Tuổi mới: ");
        double math = inputScore("Toán: ");
        double physics = inputScore("Lý: ");
        double chemistry = inputScore("Hóa: ");

        students[idx].setName(name);
        students[idx].setAge(age);
        students[idx].setScores(math, physics, chemistry);
        System.out.println("✅ Cập nhật thành công!");
    }

    // ===================== FR5 =====================
    static void deleteStudent() {
        String id = input("Nhập mã SV cần xóa: ");
        int idx = findById(id);
        if (idx == -1) {
            System.out.println("❌ Không tìm thấy!");
            return;
        }

        String confirm = input("Xác nhận xóa (Y/N): ");
        if (!confirm.equalsIgnoreCase("Y")) return;

        for (int i = idx; i < count - 1; i++)
            students[i] = students[i + 1];
        count--;
        System.out.println("✅ Đã xóa!");
    }

    // ===================== FR6 =====================
    static void calcStudent() {
        String id = input("Nhập mã SV: ");
        int idx = findById(id);
        if (idx == -1) {
            System.out.println("❌ Không tìm thấy!");
            return;
        }
        System.out.printf("ĐTB: %.2f | Xếp loại: %s\n",
                students[idx].getAvg(), students[idx].getRank());
    }

    // ===================== FR7 =====================
    static void sortMenu() {
        System.out.println("1. Theo ĐTB giảm dần");
        System.out.println("2. Theo tên A-Z");
        int c = inputInt("Chọn: ");
        if (c == 1) sortByAvg();
        else if (c == 2) sortByName();
    }

    static void sortByAvg() { // Bubble sort
        for (int i = 0; i < count - 1; i++)
            for (int j = 0; j < count - i - 1; j++)
                if (students[j].getAvg() < students[j + 1].getAvg()) {
                    Student t = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = t;
                }
        System.out.println("✅ Đã sắp xếp theo ĐTB!");
    }

    static void sortByName() { // Selection sort
        for (int i = 0; i < count - 1; i++) {
            int min = i;
            for (int j = i + 1; j < count; j++)
                if (students[j].getName().compareToIgnoreCase(students[min].getName()) < 0)
                    min = j;
            Student t = students[i];
            students[i] = students[min];
            students[min] = t;
        }
        System.out.println("✅ Đã sắp xếp theo tên!");
    }

    // ===================== FR8 =====================
    static void statistics() {
        int gioi = 0, kha = 0, tb = 0, yeu = 0;
        double sum = 0;
        Student max = students[0], min = students[0];

        for (int i = 0; i < count; i++) {
            sum += students[i].getAvg();
            if (students[i].getAvg() > max.getAvg()) max = students[i];
            if (students[i].getAvg() < min.getAvg()) min = students[i];

            switch (students[i].getRank()) {
                case "Giỏi" -> gioi++;
                case "Khá" -> kha++;
                case "Trung bình" -> tb++;
                default -> yeu++;
            }
        }

        System.out.println("Giỏi: " + gioi);
        System.out.println("Khá: " + kha);
        System.out.println("Trung bình: " + tb);
        System.out.println("Yếu: " + yeu);
        System.out.printf("ĐTB chung: %.2f\n", sum / count);
        System.out.println("SV cao nhất: " + max.getName());
        System.out.println("SV thấp nhất: " + min.getName());
    }

    // ===================== UTIL =====================
    static int findById(String id) {
        for (int i = 0; i < count; i++)
            if (students[i].getId().equalsIgnoreCase(id))
                return i;
        return -1;
    }

    static String input(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }

    static int inputInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Nhập số!");
            }
        }
    }

    static double inputScore(String msg) {
        double s;
        do {
            System.out.print(msg);
            s = Double.parseDouble(sc.nextLine());
        } while (s < 0 || s > 10);
        return s;
    }
}
