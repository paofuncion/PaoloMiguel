import java.util.Scanner;

public class StudentGradeManModified {

    static double GetAverage(double gr1, double gr2, double gr3) {

        double ave = 0;

        ave = (gr1 + gr2 + gr3) / 3;

        return ave;

    }

    public static String GetRemarks(double ave) {

        if (ave >= 60) {

            return "Passed";

        } else {

            return "Failed";

        }

    }

    public static void studInfo(String studNum, String studName, String course, String yearLevel) {

        System.out.println("Student Number\t\t:" + studNum);

        System.out.println("Student Name\t\t:" + studName);

        System.out.println("Course\t\t\t:" + course);

        System.out.println("Year Level\t\t:" + yearLevel);

    }

    public static String getEquiv(double ave, char choice) {

        String equiv = "";

        switch (Character.toUpperCase(choice)) {

            case 'L':

                if (ave >= 90 && ave <= 100) {

                    equiv = "A";

                } else if (ave >= 83 && ave <= 89) {

                    equiv = "B";

                } else if (ave >= 75 && ave <= 82) {

                    equiv = "C";

                } else if (ave >= 60 && ave <= 74) {

                    equiv = "D";

                } else {

                    equiv = "F";

                }

                break;

            case 'N':

                if (ave >= 96 && ave <= 100) {

                    equiv = "4.00";

                } else if (ave >= 90 && ave <= 95) {

                    equiv = "3.50";

                } else if (ave >= 84 && ave <= 89) {

                    equiv = "3.00";

                } else if (ave >= 77 && ave <= 83) {

                    equiv = "2.50";

                } else if (ave >= 70 && ave <= 76) {

                    equiv = "2.00";

                } else {

                    equiv = "1.00";

                }

                break;

            default:

                equiv = "Invalid";

                break;

        }

        return equiv;

    }

    public static void DisplayResults(double ave, char choice) {

        System.out.printf("Average is\t\t: %.2f%n", ave);

        if (Character.toUpperCase(choice) == 'N') {

            System.out.println("Numeric Grade is\t: " + getEquiv(ave, choice));

        } else {

            System.out.println("Letter Grade is\t\t: " + getEquiv(ave, choice));

        }

        System.out.println("Remarks\t\t\t: " + GetRemarks(ave));

    }

    public static void main(String[] args) {

        double gr1, gr2, gr3;

        Scanner in = new Scanner(System.in);

        System.out.print("Student Number\t\t:");

        String studNum = in.nextLine();

        System.out.print("Student Name\t\t:");

        String studName = in.nextLine();

        System.out.print("Course\t\t\t:");

        String course = in.nextLine();

        System.out.print("Year Level\t\t:");

        String yearLevel = in.nextLine();

        System.out.println("\nEnter Grades:");

        System.out.print("Grade 1\t\t\t: ");

        gr1 = in.nextDouble();

        System.out.print("Grade 2\t\t\t: ");

        gr2 = in.nextDouble();

        System.out.print("Grade 3\t\t\t: ");

        gr3 = in.nextDouble();

        System.out.print("\nDisplay Letter Grade or Numeric Grade[L/N]?");

        char choice = in.next().charAt(0);

        System.out.println();

        studInfo(studNum, studName, course, yearLevel);

        double average = GetAverage(gr1, gr2, gr3);

        DisplayResults(average, choice);

    }

}
 