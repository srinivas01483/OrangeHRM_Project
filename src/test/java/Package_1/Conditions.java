package Package_1;

import java.util.Scanner;

public class Conditions {
    public static void main(String[] args)
    {
        int a,b;
        a=20;
        b=30;

        if(a<b)
        {

            System.out.println("a is smaller than b");
        }


        int c,d;

        c=40;
        d=50;
        if(c>d)
        {
            System.out.println("c is less than d");
        }else {

            System.out.println("d is greater than c");

        }

        String actttle,exptitle;
        actttle="Google";
        exptitle="google";

        if(actttle.equalsIgnoreCase(exptitle))
        {
            System.out.println("Test pass");
        }else
        {
            System.out.println("Test fail");
        }
//Using Scanner
        System.out.println("Enter The First Number");
        Scanner sc=new Scanner(System.in);
                int j=sc.nextInt();
        System.out.println("Enter the Second Number");
        int k=sc.nextInt();

        if(j<k)
        {
            System.out.println("j is less than k");
        }else {

            System.out.println("k is greater than j");
        }


        //usting if condition for String

        String course;
        sc.nextLine();


    }
}
