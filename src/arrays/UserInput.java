package arrays;

//import java.io.BufferedReader;
//import java.io.IOException;
//import java.io.InputStreamReader;
import java.io.*;
import java.nio.Buffer;
import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) throws IOException {
        //1. Scanner /  nextInt, nextDouble, next, nextLine
        //2.BufferedReader
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number ");
//        int x=Integer.parseInt(sc.nextLine());  //nextInt()
//        String st=sc.nextLine();  // in scanner class when we input  String after a number , it skips the string input
//
////        double y=sc.nextDouble();
//
//        System.out.println("Entered No "+x+" "+st);

        BufferedReader br=new BufferedReader(new InputStreamReader(System.in)); //always
        System.out.println("Enter your string with buffer reader");
        String str= br.readLine();
        int xyz= Integer.parseInt(br.readLine());
        System.out.println("Entered String "+str+" "+xyz);

    }
}
