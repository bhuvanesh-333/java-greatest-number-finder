package myjava;
import java.util.Scanner;
public class Bhuvi {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);

    System.out.print("a=");
    int a = sc.nextInt();

    System.out.print("b=");
    int b = sc.nextInt();

    System.out.print("c=");
    int c = sc.nextInt();

    if (a >= b && a >= c) {
        System.out.println(a + " is the greatest value.");
    } else if (b >= a && b >= c) {
        System.out.println(b + " is the greatest value.");
    } else {
        System.out.println(c + " is the greatest value.");
}}}
