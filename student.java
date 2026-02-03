import java.util.Scanner;

public class student {

    static String[] ids = new String[100];
    static String[] names = new String[100];
    static double[] avgScores = new double[100];
    static int count = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            showMenu();
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Nhập số lượng sinh viên: ");
                    int n = Integer.parseInt(scanner.nextLine());

                    for (int i = 0; i < n; i++) {
                        System.out.println("Sinh viên thứ " + (i + 1));

                        System.out.print("Nhập ID: ");
                        ids[count] = scanner.nextLine();

                        System.out.print("Nhập tên sinh viên: ");
                        names[count] = scanner.nextLine();

                        System.out.print("Nhập điểm trung bình: ");
                        avgScores[count] = Double.parseDouble(scanner.nextLine());

                        count++;
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("Danh sách rỗng!");
                    } else {
                        System.out.println("Danh sách sinh viên:");
                        for (int i = 0; i < count; i++) {
                            System.out.println(
                                    ids[i] + " | " +
                                            names[i] + " | " +
                                            avgScores[i] + " | " +
                                            xepHang(avgScores[i]));
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nhập học lực cần tìm: ");
                    String hocLuc = scanner.nextLine();
                    System.out.println("Kết quả tìm kiếm:");
                    for (int i = 0; i < count; i++) {
                        if (xepHang(avgScores[i]).equalsIgnoreCase(hocLuc)) {
                            System.out.println(
                                    ids[i] + " | " +
                                            names[i] + " | " +
                                            avgScores[i] + " | " +
                                            xepHang(avgScores[i]));
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thoát chương trình!");
                    break;

                default:
                    System.out.println("Chức năng không hợp lệ!");
            }

        } while (choice != 5);
    }

    static void showMenu() {
        System.out.println("\n====== QUẢN LÝ MSSV ======");
        System.out.println("1. Nhập ID, tên sinh viên và điểm trung bình");
        System.out.println("2. Hiển thị danh sách sinh viên");
        System.out.println("3. Tìm kiếm sinh viên theo học lực");
        System.out.println("4. Sắp xếp theo học lực giảm dần");
        System.out.println("5. Thoát");
    }

    static String xepHang(double diem) {
        if (diem >= 8)
            return "Giỏi";
        else if (diem >= 6.5)
            return "Khá";
        else if (diem >= 5)
            return "Trung bình";
        else
            return "Yếu";
    }
}
