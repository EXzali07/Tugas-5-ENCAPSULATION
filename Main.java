import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ===== STUDENT =====
        System.out.print("Masukkan Nama Student: ");
        String sName = input.nextLine();

        System.out.print("Masukkan Alamat: ");
        String sAddress = input.nextLine();

        Student s = new Student(sName, sAddress);

        // tambah data
        s.addCourseGrade("PBO", 85);
        s.addCourseGrade("AI", 90);

        // ===== TEACHER =====
        System.out.print("\nMasukkan Nama Teacher: ");
        String tName = input.nextLine();

        System.out.print("Masukkan Alamat: ");
        String tAddress = input.nextLine();

        Teacher t = new Teacher(tName, tAddress);

        t.addCourse("PBO");
        t.addCourse("AI");

        // ===== OUTPUT =====
      System.out.println("\n===== DATA AKADEMIK =====");

// ===== STUDENT =====
System.out.println("\n[DATA STUDENT]");
System.out.println(s);
s.printGrades();
System.out.println("Rata-rata: " + s.getAverageGrade());

// ===== TEACHER =====
System.out.println("\n[DATA TEACHER]");
System.out.println(t);
}