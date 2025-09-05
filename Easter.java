//Alex 
//Calculates the day Easter falls on given a year
import java.util.*;

public class Easter{ 
    public static void main(String[] args) {
        Scanner yearInput = new Scanner(System.in);
        int y = yearInput.nextInt();
        int a = y % 19;
        System.out.println(a);
        int b = y / 100;
        System.out.println(b);
        int c = y % 100;
        System.out.println(c);
        int d = b / 4;
        System.out.println(d);
        int e = b % 4;
        System.out.println(e);
        int f = (b+5)/25;
        System.out.println(f);
        int g = (b-f+1)/3;
        System.out.println(g);
        int h = (19*a+b-d-g+15)%30;
        System.out.println(h);
        int i = c/4;
        System.out.println(i);
        int k = c%4;
        System.out.println(k);
        int r = (32+2*e+2*i-h-k)%7;
        System.out.println(r);
        int m = (a+11*h+22*r)/451;
        System.out.println(m);
        int n = (h+r-7*m+144)/31;
        System.out.println(n);
        int p = (h+r-7*m+144)%31;
        System.out.println(p);
        
        System.out.println("Easter in " + y + " will be on " + n + "/" + (p+1));
    }
}
