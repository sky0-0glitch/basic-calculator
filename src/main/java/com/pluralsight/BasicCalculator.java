package com.pluralsight;
import java.util.*;

public class BasicCalculator {
    static void main(){
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int firstNumber = myScanner.nextInt();
        System.out.println("Enter the second number: ");
        int secondNumber = myScanner.nextInt();
        myScanner.nextLine();
        System.out.println("Possible calculation: \n(A)dd \n(S)ubtract \n(M)ultiply \n(D)ivide \nPlease Select an Option");
        String operationPicked = myScanner.nextLine();
        System.out.println(firstNumber*secondNumber +" Operation: "+ operationPicked);

    }
}
