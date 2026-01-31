package lab;

import java.util.ArrayList;
import java.util.Scanner;

public class Lab2 {

    static ArrayList<String> subjects = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("enter student name: ");
        String studentId = sc.nextLine();

        System.out.println("enter subjects (type 'stop' to finish):");

        boolean progr = true;  //

        while (progr) {
            String subject = sc.nextLine();

            if (subject.equalsIgnoreCase("stop")) {
                progr = false;
            } else {
                subjects.add(subject);
            }
        }

        int[] grades = new int[subjects.size()];

        System.out.println("enter grades:");

        for (int i = 0; i < grades.length; i++) {
            System.out.print(subjects.get(i) + ": ");
            grades[i] = sc.nextInt();
        }

        int sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }

        double average = (double) sum / grades.length;

        System.out.println("Student name: " + studentId);
        System.out.println("Subjects: " + subjects);
        System.out.println("Average grade: " + average);
    }
}
