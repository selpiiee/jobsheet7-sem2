
import java.util.Scanner;

public class MainStudent {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter the number of student: ");
        int size = s.nextInt();

        SearchStudent data = new SearchStudent(size);

        System.out.println("------------------------------------------------");
        System.out.println("Input student data accordingly from smallest NIM");
        for (int i = 0; i < size; i++) {
            System.out.println("------------------------------------------------");
            System.out.print("NIM\t: ");
            int nim = s.nextInt();
            s.nextLine();
            System.out.print("Name\t: ");
            String name = s.nextLine();
            System.out.print("Age\t: ");
            int age = s.nextInt();
            s.nextLine();
            System.out.print("GPA\t: ");
            double gpa = s.nextDouble();
            s.nextLine();

            Students std = new Students(nim, age, name, gpa);
            data.add(std);
        }
        System.out.println("-------------------------------------------");
        System.out.println("Entire Student Data");
        data.display();

        System.out.println("____________________________________________");
        System.out.println("____________________________________________");
        System.out.print("Search student by NIM: ");
        int search = s.nextInt();
        System.out.println("Using sequential Search");
        int position = data.findSeqSearch(search);

        data.showPosition(search, position);
        data.showData(search, position);

        System.out.println("============================================");
        System.out.print("Search student by NIM: ");
        System.out.println("Using Binary Search");
        int positionl = data.FindBinarySearch(search, 0, size -1);

        data.showPosition(search, positionl);
        data.showData(search, positionl);
    }

}