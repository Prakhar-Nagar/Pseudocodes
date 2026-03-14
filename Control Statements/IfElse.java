/*
Pseudocode
DECLARE number: INTEGER
READ number
IF number MOD 2 = 0 THEN
    PRINT "The number is even"
ELSE
    PRINT "The number is odd"
END IF
 */

import java.util.Scanner;

public class IfElse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        if(number%2==0)
            System.out.println("the number is even");
        else
            System.out.println("the number is odd");
    }
}
