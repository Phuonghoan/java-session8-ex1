public class Student {
    // Thuộc tính
    private int id;
    private String name;
    private int age;

    // Constructor nhận tất cả các tham số
    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Phương thức hiển thị thông tin
    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age);
    }

    // Main test
    public static void main(String[] args) {
        // Tạo đối tượng Student
        Student s1 = new Student(1, "Nguyen Van A", 20);

        // In thông tin sinh viên
        s1.displayInfo();
    }
}