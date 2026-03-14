/*
Pseudocode
DECLARE a: ARRAY [2][2] of INTEGER
DECLARE sum:INTEGER
SET sum:=0
FOR r:=0 TO 1
    FOR c:=0 TO 1
        READ a[r][c]
    END FOR
END FOR
FOR r:=0 TO 1
    FOR c:=0 TO 1
        sum:= sum+a[r][c]
    END FOR
END FOR
PRINT sum
 */
import java.util.Scanner;

public class SumOfElements2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum=0;
        int[][] a=new int[2][2];
        for(int r=0 ; r<a.length ; r++)
            for(int c=0 ; c<a[0].length ; c++)
                a[r][c] = sc.nextInt();
        for(int r=0 ; r<a.length ; r++)
            for(int c=0 ; c<a[0].length ; c++)
                sum+=a[r][c];
        System.out.println("Sum: "+sum);
    }
}

