import java.util.Scanner;

public class level2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Basic Calculator
        System.out.println("Program 1: Basic Calculator");

        double number1, number2;

        System.out.print("Enter first number: ");
        number1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        number2 = sc.nextDouble();

        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;
        double division = number1 / number2;

        System.out.println("The addition, subtraction, multiplication, and division value of 2 numbers "
                + number1 + " and " + number2 + " is "
                + addition + ", " + subtraction + ", " + multiplication + ", and " + division);


        // 2. Area of Triangle
        System.out.println("\nProgram 2: Area of Triangle");

        double base, height;

        System.out.print("Enter base in cm: ");
        base = sc.nextDouble();

        System.out.print("Enter height in cm: ");
        height = sc.nextDouble();

        double areaCm = 0.5 * base * height;
        double areaInch = areaCm / (2.54 * 2.54);

        System.out.println("The Area of the triangle in sq in is " + areaInch +
                " and sq cm is " + areaCm);


        // 3. Side of Square from Perimeter
        System.out.println("\nProgram 3: Side of Square");

        double perimeter;

        System.out.print("Enter perimeter: ");
        perimeter = sc.nextDouble();

        double side = perimeter / 4;

        System.out.println("The length of the side is " + side +
                " whose perimeter is " + perimeter);


        // 4. Distance Conversion
        System.out.println("\nProgram 4: Distance Converter");

        double distanceInFeet;

        System.out.print("Enter distance in feet: ");
        distanceInFeet = sc.nextDouble();

        double yards = distanceInFeet / 3;
        double miles = yards / 1760;

        System.out.println("The distance in yards is " + yards +
                " while the distance in miles is " + miles);


        // 5. Total Purchase Price
        System.out.println("\nProgram 5: Purchase Price");

        double unitPrice;
        int quantity;

        System.out.print("Enter unit price: ");
        unitPrice = sc.nextDouble();

        System.out.print("Enter quantity: ");
        quantity = sc.nextInt();

        double totalPrice = unitPrice * quantity;

        System.out.println("The total purchase price is INR " + totalPrice +
                " if the quantity " + quantity +
                " and unit price is INR " + unitPrice);


        // 6. Quotient and Remainder
        System.out.println("\nProgram 6: Quotient and Remainder");

        int num1, num2;

        System.out.print("Enter first number: ");
        num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        num2 = sc.nextInt();

        int quotient = num1 / num2;
        int remainder = num1 % num2;

        System.out.println("The Quotient is " + quotient +
                " and Reminder is " + remainder +
                " of two number " + num1 + " and " + num2);


        // 7. Int Operations
        System.out.println("\nProgram 7: Integer Operations");

        int a, b, c;

        System.out.print("Enter value of a: ");
        a = sc.nextInt();

        System.out.print("Enter value of b: ");
        b = sc.nextInt();

        System.out.print("Enter value of c: ");
        c = sc.nextInt();

        int result1 = a + b * c;
        int result2 = a * b + c;
        int result3 = c + a / b;
        int result4 = a % b + c;

        System.out.println("The results of Int Operations are "
                + result1 + ", " + result2 + ", " + result3 + ", and " + result4);


        // 8. Double Operations
        System.out.println("\nProgram 8: Double Operations");

        double da, db, dc;

        System.out.print("Enter value of a: ");
        da = sc.nextDouble();

        System.out.print("Enter value of b: ");
        db = sc.nextDouble();

        System.out.print("Enter value of c: ");
        dc = sc.nextDouble();

        double dresult1 = da + db * dc;
        double dresult2 = da * db + dc;
        double dresult3 = dc + da / db;
        double dresult4 = da % db + dc;

        System.out.println("The results of Double Operations are "
                + dresult1 + ", " + dresult2 + ", " + dresult3 + ", and " + dresult4);

        sc.close();
    }
}