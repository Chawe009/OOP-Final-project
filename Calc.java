import java.util.Scanner;

public class Calc{
    static double[] quizscores;
    static double[] assignmentscores;
    static double[] projectscores;
    static double midsemscore;
    static double finalscore;
    static double attendance;

    public static double average(double[] scores){
        if (scores.length == 0){
            return 0;
        }
        else{
        double sum = 0;
        for (int i = 0; i < scores.length; i++){
            sum = sum + scores[i];
        }
        double grade = sum/scores.length;
        return grade;
        }
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("How many quizzes did you take?");
        int numQuizzes = input.nextInt();
        if (numQuizzes < 0){
            System.out.println("Invalid input");;
        }
        else{
            quizscores = new double[numQuizzes];
            for (int i = 0; i < numQuizzes; i++){
                System.out.println("Enter score for quiz " + (i + 1) + ":");
                quizscores[i] = input.nextDouble();
            }
        }

        System.out.println("How many assignments did you complete?");
        int numAssignments = input.nextInt();
        if (numAssignments < 0){
            System.out.println("Invalid input.");
        }
        else{
            assignmentscores = new double[numAssignments];
            for (int i = 0; i < numAssignments; i++){
            System.out.println("Enter score for assignment " + (i + 1) + ":");
            assignmentscores[i] = input.nextDouble();
            }
        }

        System.out.println("How many projects did you complete?");
        int numProjects = input.nextInt();
        if (numProjects < 0){
            System.out.println("Invalid input.");
        }
        else{
            projectscores = new double[numProjects];
            for (int i = 0; i < numProjects; i++){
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

        double quizGrade = average(quizscores) * 0.2;
        double assignmentGrade = average(assignmentscores) * 0.15;
        double projectGrade = average(projectscores) * 0.1;
        double midsemGrade = midsemscore * 0.2;
        double finalGrade = finalscore * 0.3;
        double attendanceGrade = attendance * 0.05;

        double totalGrade = quizGrade + assignmentGrade + projectGrade + midsemGrade + finalGrade + attendanceGrade;
        totalGrade = Math.round(totalGrade * 100.0) / 100.0;
        
        System.out.println("Overall Grade: " + totalGrade + "%");

        input.close();
    }
}