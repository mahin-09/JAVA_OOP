
public class pp8_c {

    public static void main(String[] args) {

        double[][] gradePoints = {
            {4.00, 3.75, 3.50, 3.25, 4.00},
            {3.50, 3.75, 3.00, 3.25, 3.50},
            {4.00, 4.00, 3.75, 3.50, 3.75},
            {3.00, 3.25, 3.50, 3.75, 3.00},
            {3.75, 3.50, 4.00, 4.00, 3.75}
        };

        double[] credits = {3, 3, 2, 2, 1};

        for (int i = 0; i < 5; i++) {

            double totalGrade = 0;
            double totalCredits = 0;

            for (int j = 0; j < 5; j++) {

                totalGrade += gradePoints[i][j] * credits[j];

                totalCredits += credits[j];
            }

            double cgpa = totalGrade / totalCredits;

            System.out.println("Student " + (i + 1) +
                    " CGPA: " + cgpa);
        }
    }
}
