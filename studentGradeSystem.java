package practice;
import java.util.ArrayList;
import java.util.Scanner;
public class studentGradeSystem {
    static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<String> students = new ArrayList<>();
        ArrayList<Integer> grades = new ArrayList<>();
        String[] menu = {"1. Add Student ", "2. Input Grades ", "3. View All Student ", "4. View Class Average ", "5. Exit "};
        boolean isProgram = true;
        boolean isMenu = true;
        while (isProgram){
            while (isMenu){
                System.out.println("---MENU---");
                for (String menu1 : menu){
                    System.out.println(menu1);
                }
                System.out.print("Choice? ");
                char isChoice = s.next().charAt(0);
                s.nextLine();
                if (isChoice == '1'){
                    boolean isAddStudent = true;
                    boolean isNew = true;
                    while (isAddStudent) {
                        if (isNew) {
                            System.out.println("---ADD STUDENT---");
                            System.out.print("Student Name: ");
                            String isName = s.nextLine();
                            students.add(isName);
                            System.out.println("STUDENT ADDED SUCCESSFULLY!");

                        }
                        System.out.print("Would you like to add another Student?(y/n) ");
                        char isAdd = s.next().charAt(0);
                        if (isAdd == 'y') {
                            isAddStudent = true;
                        } else if (isAdd == 'n') {
                            isAddStudent = false;
                        } else {
                            System.out.println("INVALID CHOICES");
                        }
                        s.nextLine();
                    }

                } else if (isChoice == '2') {
                    if (students.size() <= 0) {
                        System.out.println("NO STUDENT AVAILABLE. ADD STUDENT FIRST!");
                    } else{
                        System.out.println("---INPUT GRADES---");
                        for (String isStudent : students) {
                            System.out.print("Enter grade for " + isStudent + ": ");
                            int grade = s.nextInt();
                            s.nextLine(); // consume newline
                            grades.add(grade);
                        }
                    }
                } else if (isChoice == '3') {
                    if (students.size() <= 0) {
                        System.out.println("NO STUDENT EXIST!");
                    } else{
                        System.out.println("---VIEW ALL STUDENT---");
                        System.out.println("---STUDENT LIST---");
                        for (int i = 0; i < students.size(); i++) {
                            System.out.println(students.get(i) + " - " + grades.get(i));
                        }
                    }
                } else if (isChoice == '4') {
                    for (int i = 0; i < students.size(); i++) {
                        System.out.println(students.get(i) + " - " + grades.get(i));
                    }
                    int sum = 0;
                    for (int g : grades){
                        sum += g;
                    }
                    double isAverage = sum / grades.size();
                    System.out.println("Class Average: " + isAverage);
                } else if (isChoice == '5') {
                    System.out.println("PROGRAM ENDED, GOODBYE!");
                    return;
                }
            }
        }
    }
}
