public class NumberDemo {
    public static void main(String[] args) {

        double quizeResults1 = 90.45;
        double quizeResults2 = 88.44;
        double quizeResults3 = 100.00;

        double gradeAverage = (quizeResults1 + quizeResults2 + quizeResults3)/3;

        System.out.println("Grade exam 1: " + quizeResults1);
        System.out.println("Grade exam 2: " + quizeResults2);
        System.out.println("Grade exam 3: " + gradeAverage);
        System.out.format("Average: %.3f ", gradeAverage);
    }
}
