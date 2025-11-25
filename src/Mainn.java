import java.util.*;


public class Mainn {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        StudentDAO sdao = new StudentDAO();
        ResultDAO rdao = new ResultDAO();

        while (true) {
            System.out.println("\n--- Student Result Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Add Result");
            System.out.println("5. View Results");
            System.out.println("6. Delete Result");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Course: ");
                    String course = sc.nextLine();

                    sdao.addStudent(new Student(id, name, course));
                    break;

                case 2:
                    sdao.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter ID to delete: ");
                    sdao.deleteStudent(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    System.out.print("Marks: ");
                    int marks = sc.nextInt();

                    String grade = (marks >= 90) ? "A" :
                            (marks >= 75) ? "B" :
                                    (marks >= 60) ? "C" : "D";

                    rdao.addResult(new Result(sid, marks, grade));
                    break;

                case 5:
                    rdao.viewResults();
                    break;

                case 6:
                    System.out.print("Enter ID to delete result: ");
                    rdao.deleteResult(sc.nextInt());
                    break;

                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }
}
