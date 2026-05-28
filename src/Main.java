import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        // TRYNNA REFRESH EVERYTHING

    // INTEGER

        int age = 22;
        int year = 2026;
        int quantity = 1;


    // DOUBLE

        double price = 19;
        double gpa = 4.0;
        double temp = -12.5;
        double szcore = 1.3;


    // CHAR

        char grade = 'A';
        char symbol = '!';
        char currency = '$';

    // BOOLEAN

        boolean isStudent = true;
        boolean forSale = true;
        boolean isOnline = true;


        double width = 0;
        double height = 0;
        double area = 0;

        System.out.print("Enter the width:  ");
        width = scanner.nextDouble();

        System.out.print("Enter the height:  ");
        height = scanner.nextDouble();

        area = width * height;

        System.out.println("The area is:  " + area + "cm²" );

                scanner.close();

    }
}