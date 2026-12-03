import java.util.ArrayList;
import java.util.Scanner;

public class StudentMarksRecord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> marks = new ArrayList<Integer>();

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter mark: ");
            marks.add(sc.nextInt());
        }

        int max = marks.get(0);
        int min = marks.get(0);

        for (int m : marks) {
            if (m > max)
                max = m;

            if (m < min)
                min = m;
        }

        System.out.println("Marks: " + marks);
        System.out.println("Highest Mark: " + max);
        System.out.println("Lowest Mark: " + min);

        sc.close();
    }
}