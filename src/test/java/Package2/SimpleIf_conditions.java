package Package2;

import java.time.Year;
import java.util.Scanner;

public class SimpleIf_conditions {

    public static void main (String[] args) {
        //Simple if Conditions
        int a, b;
        a = 40;
        b = 50;
        if (a > b) {
            System.out.println("a is big");

        }

//if &else conditions

        if (a > b) {
            System.out.println("a is greater ddthan b");

        } else {

            System.out.println("a is not big");
        }

        //if condition insise another if condition

        if (a > b) {
            System.out.println("a is greater thab b");
        } else if (b > a) {
            System.out.println("b is graeter than a");

        }

        String exptitle, acttitle;
        exptitle = "Google";
        acttitle = "google";

        if (exptitle.equalsIgnoreCase(acttitle)) {

            System.out.println("Test Pass");
        } else {

            System.out.println("Test Fail");
        }

        //using scanner classs
        String course;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter course code");
        course = sc.nextLine();
        if (course.equalsIgnoreCase("s")) {
            System.out.println("Selenium");
        } else if (course.equalsIgnoreCase("p")) {
            System.out.println("python");
        } else if (course.equalsIgnoreCase("j")) {
            System.out.println("java");
        } else

            System.out.println("iNvalid Course code");


        //Switch case statement

        String coursecode;
        System.out.println("Enter course code");
        coursecode = sc.nextLine();

        switch (coursecode.toLowerCase()) {
            case "s":
                System.out.println("Selenium");
                break;
            case "P":
                System.out.println("Python Programme");
                break;
            case "sb":
                System.out.println("springboot");
                break;
            default:
                System.out.println("invalid code");

        }

        //while condition

        int i = 1;
        while (i <= 100) {
            System.out.println(i);
            i++;
        }
        System.out.println("End of the while loop");


        //do whileloop

        int j = 101;
        do {


            System.out.println(j);
            j++;

        } while(j<=100);
        System.out.println("end of the While loop for dowhile");


//intilizing string whileloop

        String acource;
        System.out.println("do you want to continue");
        acource=sc.nextLine();
        while(acource.equalsIgnoreCase("y"))
        {
            System.out.println("loop executed");
acource=sc.nextLine();
        }

        System.out.println("loop ended");



    }


}
