package ex1;

import data.Student;
import data.studentList;
import java.util.Scanner;

public class EX1 {

    public static void main(String[] args) {
        EX1 app = new EX1();
        app.fearture();
    }

    public void fearture() {
        studentList manager = new studentList(5);

        Scanner sc = new Scanner(System.in);
        while (true) {

            try {

                System.out.println("=========please choice your self=============");
                System.out.println("1.find Student");
                System.out.println("2.add Student");
                System.out.println("3.update Student");
                System.out.println("4.delete Student");
                System.out.println("5.showall Student");
                System.out.println("6.Exit");

                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {

                    case 1:
                        System.out.println("1.find Student");

                        manager.findStudentByName();
                        break;
                    case 2:
                        System.out.println("--- ADD NEW STUDENT ---");
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter GPA: ");
                        double gpa = sc.nextDouble();
                        sc.nextLine();

                        Student newStu = new Student(name, gpa);

                        // Truyền đối tượng này làm tham số cho hàm add
                        manager.addStudent(newStu);
                        break;
                    case 3:
                        System.out.println("3.update Student");
                        manager.updateGpAByName();
                        break;

                    case 4:
                        System.out.println("4.delete Student");
                        manager.deleteStudentByName();
                        break;
                    case 5:
                        System.out.println("5.showall Student");
                        manager.showAllStudent();
                    case 6:
                        System.out.println("6.Exit");
                        return;
                    default:
                        System.out.println("invalid");
                }

            } catch (Exception e) {
                System.out.println("please enter new information");
                sc.nextLine();
            }
        }

    }

}
