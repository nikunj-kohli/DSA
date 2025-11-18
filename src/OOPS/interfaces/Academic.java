    package OOPS.interfaces;

    import java.util.Scanner;

    public class Academic {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            String[] names = new String[3];
            int[] ages = new int[3];
            int[] rollNumbers = new int[3];
            int[][] marks = new int[3][3];
            double[] averages = new double[3];

            for (int i = 0; i < 3; i++) {
                names[i] = sc.nextLine();
                ages[i] = Integer.parseInt(sc.nextLine());
                rollNumbers[i] = Integer.parseInt(sc.nextLine());
                marks[i][0] = Integer.parseInt(sc.nextLine());
                marks[i][1] = Integer.parseInt(sc.nextLine());
                marks[i][2] = Integer.parseInt(sc.nextLine());
                averages[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;
            }

            int topStudentIndex = 0;
            for (int i = 1; i < 3; i++) {
                if (averages[i] > averages[topStudentIndex]) {
                    topStudentIndex = i;
                }
            }

            System.out.printf("Top Student: Name: %s, Age: %d, Roll Number: %d, Marks: %d %d %d, Average: %.2f%n",
                    names[topStudentIndex],
                    ages[topStudentIndex],
                    rollNumbers[topStudentIndex],
                    marks[topStudentIndex][0],
                    marks[topStudentIndex][1],
                    marks[topStudentIndex][2],
                    averages[topStudentIndex]);

            sc.close();
        }
    }