import java.util.Scanner;

public class Calc {
    static double[] quizscores;
    static double[] assignmentscores;
    static double[] projectscores;
    static double[] gradesForGPA;
    static double midsemscore;
    static double finalscore;
    static double attendance;

    public static double average(double[] scores) {
        if (scores.length == 0) {
            return 0;
        } else {
            double sum = 0;
            for (int i = 0; i < scores.length; i++) {
                sum = sum + scores[i];
            }
            double grade = sum / scores.length;
            return grade;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("How many quizzes did you take?");
        int numQuizzes = input.nextInt();
        if (numQuizzes < 0) {
            System.out.println("Invalid input");
            ;
        } else {
            quizscores = new double[numQuizzes];
            for (int i = 0; i < numQuizzes; i++) {
                System.out.println("Enter score for quiz " + (i + 1) + ":");
                quizscores[i] = input.nextDouble();
            }
        }

        System.out.println("How many assignments did you complete?");
        int numAssignments = input.nextInt();
        if (numAssignments < 0) {
            System.out.println("Invalid input.");
        } else {
            assignmentscores = new double[numAssignments];
            for (int i = 0; i < numAssignments; i++) {
                System.out.println("Enter score for assignment " + (i + 1) + ":");
                assignmentscores[i] = input.nextDouble();
            }
        }

        System.out.println("How many projects did you complete?");
        int numProjects = input.nextInt();
        if (numProjects < 0) {
            System.out.println("Invalid input.");
        } else {
            projectscores = new double[numProjects];
            for (int i = 0; i < numProjects; i++) {
                System.out.println("Enter score for project " + (i + 1) + ":");
                projectscores[i] = input.nextDouble();
            }
        }

        System.out.println("Enter your midsem score:");
        midsemscore = input.nextDouble();

        System.out.println("Enter your final score:");
        finalscore = input.nextDouble();

        System.out.println("Enter your attendance score:");
        attendance = input.nextDouble();

        System.out.println("How many courses did you take?");
        int forGpa = input.nextInt();
        if (forGpa < 0) {
            System.out.println("Invalid Input");
        } else {
            gradesForGPA = new double[forGpa];
            for (int i = 0; i < forGpa; i++) {
                System.out.println("Enter your score for course" + (i + 1) + "(Whole numbers only):");
                int score = input.nextInt();
                if (score > 0 && score <= 100) {
                    switch (score / 10) {
                        case 10:
                        case 9:
                            gradesForGPA[i] = 4.0;
                            break;
                        case 8:
                            gradesForGPA[i] = 3.0;
                            break;
                        case 7:
                            gradesForGPA[i] = 2.0;
                            break;
                        case 6:
                            gradesForGPA[i] = 1.0;
                            break;
                        default:
                            gradesForGPA[i] = 0.0;
                    }
                } else {
                    System.out.println("Invalid Input");
                    break;
                }
            }
        }

        double quizGrade = average(quizscores) * 0.2;
        double assignmentGrade = average(assignmentscores) * 0.15;
        double projectGrade = average(projectscores) * 0.1;
        double midsemGrade = midsemscore * 0.2;
        double finalGrade = finalscore * 0.3;
        double attendanceGrade = attendance * 0.05;
        double totalPoints = 0;
        double totalCredits = 0;

        for (int i = 0; i < forGpa; i++) {
            System.out.println("Enter course " + (i + 1) + " credit hours:");
            int credits = input.nextInt();

            totalPoints += gradesForGPA[i] * credits;
            totalCredits += credits;
        }
        double finalGPA = totalPoints / totalCredits;

        double totalGrade = quizGrade + assignmentGrade + projectGrade + midsemGrade + finalGrade + attendanceGrade;
        totalGrade = Math.round(totalGrade * 100.0) / 100.0;

        System.out.println("Overall Grade: " + totalGrade + "%");
        System.out.println("GPA: " + Math.round(finalGPA) * 100.0 / 100.0);

        input.close();
    }
}
