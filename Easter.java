// Aaron Johnson
// This program will calculate the date easter falls on given a year after 1583.
import java.util.*;

public class Easter{
    public static void main(String[] args) {
        //code goes here
        Scanner scanner = new Scanner(System.in); //this allows you to read input from the user.
        int y = scanner.nextInt(); // reads the next number the user types. 
        int a = y % 19;
        System.out.println("a = "+a);
        int b = y / 100;
        int c = y % 100;
        int d = b / 4; //finds value for d
        int e = b%4; //finds value for e
        int f = (b+8)/25; //finds value for f
        int g = (b- f + 1)/3; //finds value for g
        int h = (19 * a + b - d - g + 15)%30; //finds value for h
        int i = c/4; //finds value for i
        int k = c%4; //finds value for k
        int r = (32 + 2 * e + 2 * i - h - k)%7; //finds value for r
        int m = (a + 11 * h + 22 * r)/451; //finds value for m
        int n = (h + r - 7 * m + 114)/31; //finds value for n
        int p =(h + r - 7 * m + 114)%31; //finds value for p
        System.out.println("b = "+b); 
        System.out.println("c = " +c);
        System.out.println("d = "+d);
        System.out.println("e = "+e);
        System.out.println("f = "+f);
        System.out.println("g = "+g);
        System.out.println("h = "+h);
        System.out.println("i = "+i);
        System.out.println("k = "+k);
        System.out.println("r = "+r);
        System.out.println("m = "+m);
        System.out.println("n = "+n);
        System.out.println("p = "+p);
        System.out.println("Therefore, Easter was on " + n +"/" + (p+1) +"/"+ y);
    }
}

