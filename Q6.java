public class Q6 {
    static double[] weights = {0.3, 0.3, 0.4};

    static double average(int m1, int m2, int m3) {
        return m1 * weights[0] + m2 * weights[1] + m3 * weights[2];
    }

    static String grade(double avg) {
        return avg >= 90 ? "A" : avg >= 75 ? "B" : avg >= 60 ? "C" : "F";
    }

    static boolean twoSubjectsOk(int m1, int m2, int m3) {
        System.out.print("[subject check ran] ");
        return (m1 >= 35 && m2 >= 35) || (m1 >= 35 && m3 >= 35) || (m2 >= 35 && m3 >= 35);
    }

    static boolean passed(double avg, int m1, int m2, int m3) {
        return avg >= 40 && twoSubjectsOk(m1, m2, m3);
    }

    public static void main(String[] args) {
        int[][] students = {
            {95, 92, 90},
            {80, 76, 70},
            {60, 30, 62},
            {20, 30, 40},
            {45, 20, 25}
        };
        for (int i = 0; i < students.length; i++) {
            int m1 = students[i][0], m2 = students[i][1], m3 = students[i][2];
            double avg = average(m1, m2, m3);
            System.out.print("Student " + (i + 1) + " marks=" + m1 + "," + m2 + "," + m3
                    + " avg=" + String.format("%.2f", avg) + " grade=" + grade(avg) + " ");
            boolean p = passed(avg, m1, m2, m3);
            System.out.println("pass=" + p);
        }
    }
}
