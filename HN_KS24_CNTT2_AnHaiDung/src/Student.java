import java.util.Scanner;

public class Student {
    private String id;
    private String name;
    private double score;

    public Student() {
    }

    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getRank(){
        if (score >= 8.0){
            return "Giỏi";
        } else if (score >= 6.5 && score < 8.0){
            return "Khá";
        } else {
            return "Trung bình";
        }
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", score=" + score +
                '}';
    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Student[] students = new Student[100];
        int currentIndex = 0;
        int choice;
        do {
            System.out.println("""
                ===== QUẢN LÝ ĐIỂM SINH VIÊN =====
                1. Nhập danh sách sinh viên
                2. Hiển thị danh sách sinh viên
                3. Tìm kiếm sinh viên theo Học lực
                4. Sắp xếp theo học lực giảm dần
                5. Thoát
                ==================================
                """);
            System.out.print("Chọn chức năng:");
            choice = Integer.parseInt(input.nextLine());
            switch (choice){
                case 1:
                    System.out.print("nhập số lượng sinh viên: ");
                    int n = Integer.parseInt(input.nextLine());
                    for (int i = 0; i < n; i++) {
                        System.out.println("sinh viên thứ: " + i + ":");
                        String id;
                        while (true) {
                            System.out.print("Nhập id sinh viên: ");
                            id = input.nextLine().trim();
                            if (id.matches("^SV\\d{3}$")) {
                                break;
                            }
                            System.out.println("Id không hợp lệ phải bắt đầu bằng SV và theo sau là 3 chữ số");
                        }
                        System.out.println("Nhập tên sinh viên");
                        String name = input.nextLine();
                        double score;
                        while (true) {
                            System.out.print("Nhập điểm (0-10): ");
                            score = Double.parseDouble(input.nextLine().trim());
                            if (score >= 0 && score <= 10) {
                                break;
                            }
                            System.out.println(" Điểm phải > 0 và < 10");
                        }
                        students[currentIndex] = new Student(id, name, score);
                        currentIndex++;
                    }
                    break;
                case 2:
                    if (currentIndex == 0) {
                        System.out.println("Danh sách rỗng");
                    } else {
                        System.out.println("Danh sách sinh viên:");
                        for (int i = 0; i < currentIndex; i++) {
                            System.out.println(students[i]);
                        }
                    }
                    break;
                case 3:
                    if (currentIndex == 0) {
                        System.out.println("Danh sách rỗng");
                    } else{
                        System.out.println("Nhập học lực: ");
                        String findRank = input.nextLine();
                        boolean check = false;
                        for (int i = 0; i < currentIndex; i++) {
                            if (students[i].getRank().equals(findRank)) {
                                System.out.println(students[i]);
                                check = true;
                            }
                        }
                        if (check){

                        }else {
                            System.out.println("Không tìm thấy sinh viên");
                        }
                    }

                    break;
                case 4:
                    if (currentIndex == 0) {
                        System.out.println("Danh sách rỗng");
                        break;
                    }
                    for (int i = 0; i < currentIndex - 1; i++) {
                        for (int j = 0; j < currentIndex - 1 - i; j++) {
                            if (students[j].getScore() < students[j + 1].getScore()) {
                                Student temp = students[j];
                                students[j] = students[j + 1];
                                students[j + 1] = temp;
                            }
                        }
                    }
                    System.out.println("Sắp xếp thành công");
                    break;
                case 5:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("không thuộc menu");
            }

        }while (choice != 5);


    }
}
