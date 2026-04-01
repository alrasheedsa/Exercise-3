package org.example;
import java.util.Scanner;
public class Main {
    static void main() {

        Scanner scanner = new Scanner(System.in);

        // Q1 - start iteration from 1 to 100, then check every number is multiple of 3 or 5 or both
        for (int i = 1; i <= 100; i++)
        {

            if (i % 3 == 0 && i % 5 == 0)
            {
                System.out.println("FizzBuzz");
            }
            else if (i % 3 == 0)
            {
                System.out.println("Fizz");
            }
            else if (i % 5 == 0)
            {
                System.out.println("Buzz");
            }
            else {
                System.out.println(i);
            }
        }

        // Q2 step 1. take string input and save it into "originalString"
        //    step 2. set the length = originalString.length
        //         3. Start from last char in string and decrease then save Char into reversedString until i=0
        //         4. print before and after
        System.out.print("Enter string to reverse: ");
        String originalString = scanner.nextLine();
        String reversedString = "";


        int length = originalString.length();
        for (int i = length - 1; i >= 0; i--) {
            reversedString = reversedString + originalString.charAt(i);
        }

        System.out.println("Before: " + originalString);
        System.out.println("After everse: " + reversedString);

        // Q3 - set fact start with 1 then ask for write number
        // then check if num < 0 or not, if not continue to for loop that start from (1 to number)
        // then calculate fact by 'fact = fact * i;'
        int fact = 1;
        System.out.println("Enter number :");
        int number = scanner.nextInt();

        if (number < 0){
            System.out.println("Can't find factorial number of "+ number);
        } else {
            for (int i = 1; i<= number; i++){
                fact = fact * i;
            }
            System.out.println("This is the factorial of "+number+" is :"+fact);
        }

        // Q4 - first set result = 1 then take two numbers from user
        // then start loop from 1 until <= exponent, then calculate result = result * base;
        int result = 1;
        System.out.println("enter base numbar: ");
        int base = scanner.nextInt();

        System.out.println("enter exponent number: ");
        int exponent = scanner.nextInt();

        for (int i = 1; i <= exponent ; i++){
            result = result * base;
        }
        System.out.println(base + " ^ "+ exponent+ " = "+ result);


        // Q5 - set Even and odd = 0
        // then ask for numbers of integer thne assign it into countNum
        // then start loop from 0 to number of integer -1
        // then check if inputNumber % 2 == 0 or not to take Sum
        int evenSum = 0;
        int oddSum = 0;

        System.out.print("Enter number of integer: ");
        int countNum = scanner.nextInt();

        System.out.println("Enter the " + countNum + " integer :");

        for (int i = 0; i < countNum; i++)
        {
            System.out.print("Enter number " + (i + 1) + " : ");
            int inputNumber = scanner.nextInt();
            if (inputNumber % 2 == 0)
            {
                evenSum += inputNumber;
            } else
            {
                oddSum += inputNumber;
            }
        }
        System.out.println("\nSum of even integer: " + evenSum);
        System.out.println("Sum of odd integer: " + oddSum);

        // Q6 - ask for number from user then set num as prime
        // then try to find is it prime or not 'if (num % i == 0)'

        System.out.print("Enter number: ");
        int num = scanner.nextInt();

        boolean isPrime = true;

        if (num <= 1)
        {
            isPrime = false;
        } else {
            for (int i = 2; i < num; i++)
            {
                if (num % i == 0)
                {
                    isPrime = false;
                }
            }
        }
        if (isPrime) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }


        // Q7 - start from week 1 then in the second for loop print from 1-7 days
        for (int week = 1; week <= 4; week++)
        {
            System.out.println("Week " + week);

            for (int day = 1; day <= 7; day++)
            {
                System.out.println("Day " + day);
            }
        }

        // Q8 - first ask for input string then start loop ot reverse word
        // then compare word.equals(reversedWord) or not
        System.out.print("Enter word: ");
        String word = scanner.next();
        String reversedWord = "";

        for (int i = word.length() - 1; i >= 0; i--)
        {
            reversedWord = reversedWord + word.charAt(i);
        }

        if (word.equals(reversedWord))
        {
            System.out.println("word is palindrome");
        } else
        {
            System.out.println("word is NOT palindrome");
        }

    }
}
