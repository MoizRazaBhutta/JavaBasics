import java.awt.*;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
//        int x = 10;
//        System.out.println("Value of x is:");
//        System.out.println(x);
//        // Primitive types store different values
//        byte a = 10;
//        byte b = a;
//        // If I change a, b remains same
//        a = 25;
//        System.out.println(a);
//        System.out.println(b); // b remains 10
//        // By default, int is the value
//        // Max value of int = 2,147,483,647
//        long c = 3_000_000_000L; // Without L we get compile error
//        // Reference type gets copy
//        Point p1 = new Point(1,1);
//        Point p2 = p1;
//        // Change p1 coords
//        p1.x = 5;
//        p1.y = 5;
//
//        // p2 also get changes
//        System.out.println(p2);
//        // String are reference type in java
//        String str1 = "Original String";
//        String str2 = str1;
//
//        str1 = "Changed String"; // New instance of another string as this is equal to str1 = new String("Changed String");
//        System.out.println(str2); // That is why this remains Original despite str1 being changed.
//        System.out.println(str1);
//
//        // String has many methods
//        System.out.println(str1.replace("String","Word")); // replace does not modify original string
//        System.out.println(str1.length());
//        System.out.println(str1.endsWith("String"));
//        System.out.println("Hello \"World\""); // Escape characters
//        System.out.println("Hello C:\\Programs\\HelloWorld");
//
//        // Arrays are reference type
//        int[] numbers = new int[5];
//        numbers[0] = 5;
//        numbers[1] = 2;
//        // To display array in console we convert to string using Arrays class
//        System.out.println(Arrays.toString(numbers));
//
//        // We can also initialize array like this
//        int[] numbers2 = {1,2,3,5,6};
//        System.out.println(Arrays.toString(numbers2));
//
//        // Multi dimensional array
//        int[][] multiDimensionArray = {{1,2,3},{8,9,7}};
//        System.out.println(Arrays.deepToString(multiDimensionArray));
//
//        // Constants in Java
//        final float PI = 3.14F; // same as const a = 10; in js
//        //PI = 1; we cant do this now as reassingment is not possible
//
//        double division = (double) 10/ (double) 3; // we have to cast this as int div = 10/3 results in 3 as its not a floating number
//        System.out.println(division);
//
//        // Casting
//        // Implicit casting happens when we dont gonna lose data
//        // byte > short > int > long > float > double
//        // float and double are more precise
//        short sh1 = 1; // 2 bytes
//        int int1= sh1 + 2; // 4 bytes (Java implicitly converts short to int as its smaller to larger data type)
//        System.out.println(int1);
//        // note here 2 is int but it gets converted to double
//        double db1 = 1.1 + 2;
//        System.out.println(db1);
//
//        // We can explicity cast when we want
//        int int2 = (int)1.1 + 2;
//        // Explicit casting can only be done to related types
//
//        // But we can parse unrelated types using wrapper classes for integer wrapper class is Integer and method is parseInt
//        String str3 = "10";
//        int y = Integer.parseInt(str3) + 4;
//        System.out.println(y);
        // April 26
        // Math class
//        int res = Math.round(1.1F);
//        System.out.println(res);
//
//        int res2 = (int) Math.ceil(1.1F);
//        System.out.println(res2);
//
//        // NumberFormat is abstract class so no initialization
//        NumberFormat currency = NumberFormat.getCurrencyInstance(); // This creates instance
//        String resCurr = currency.format(123.46);
//        System.out.println(resCurr);
//
//        String perc = NumberFormat.getPercentInstance().format(0.785);
//        System.out.println(perc);
//
//        // Input in Java
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Age:");
//        byte age = scanner.nextByte();
//        System.out.println("Your age is:"+ age);

        // TODO Mortgage calculator
        // 1. Create a mortgage calculator which takes Principal, annual interest rate and period in years as input and returns mortgage calculator
        // Use Math.pow class for calculating power
//        Scanner scanner = new Scanner(System.in);
//        final int MONTHS_IN_YEAR = 12;
//        final int PERCENTAGE = 100;
//        System.out.print("Enter Principal Amount: ");
//        int principal = scanner.nextInt();
//
//        System.out.print("Enter Annual Interest Rate: ");
//        float interestRate = scanner.nextFloat();
//        float interestRateInPerc = interestRate / PERCENTAGE;
//        float monthlyInterestRate = interestRateInPerc / MONTHS_IN_YEAR;
//        System.out.println("Interest Rate is: "+ NumberFormat.getPercentInstance().format(interestRateInPerc));
//
//        System.out.print("Enter Number of years: ");
//        byte years = scanner.nextByte();
//        int numberOfMonths = years * MONTHS_IN_YEAR;
//
//        int numberOfPayments = numberOfMonths;
//
//        // Mortgage formula
//        double mortgage = principal *
//                (monthlyInterestRate * Math.pow(1 + monthlyInterestRate, numberOfPayments)) /
//                (Math.pow(1 + monthlyInterestRate, numberOfPayments) - 1);
//        String mortgageValue = NumberFormat.getCurrencyInstance().format(mortgage);
//
//        System.out.println("Monthly Mortgage Payment is: "+ mortgageValue);

        // For loop in Java
        for(int i=0;i < 5;i++){
            System.out.println("Value of i is: "+ i );
        }

        // While loop
        int j = 0;
        while(j < 5){
            System.out.println("Value of j is: "+ j );
            j++;
        }

        // For each loop
        String[] fruits = {"Apple","Mango","Orange"};
        // This is foreach loop like js
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}
