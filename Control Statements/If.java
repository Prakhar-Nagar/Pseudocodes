/*
Pseudocode
DECLARE number: INTEGER
READ number
IF number > 0 THEN
    PRINT "The number is positive"
END IF
 */

import java.util.Scanner;

public class If {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        if(number>0)
            System.out.println("The number is positive");
    }
}
