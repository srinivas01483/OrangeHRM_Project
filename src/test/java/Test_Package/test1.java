package Test_Package;

import java.util.ArrayList;
import java.util.Scanner;

public class test1 {

    public static void main(String[] args) {

/*
        byte age = 28;
        int salary = 100000;
        short markss = 98;
        long turnover = 1000000000;

        //Real numbers
        double x = 128.97;
        double y = 134.98;
        float z = 123.98f;

        //boolean

        boolean isworking;
        isworking=true;

        char gender;
        gender='m';
        System.out.println(gender);

        System.out.println(" Age " +age+ " salary " + salary+ " marks " +marks+ " turnover " +turnover );


        String str="Srinivas";
        int saly=1515;

        System.out.println(str.length());

        //capturing char at position
char xy=str.charAt(0);
        System.out.println(xy);

        //capturing string converting lower case to upercase

        String u=str.toUpperCase();
        System.out.println(u);
        String w = str.toLowerCase();
        System.out.println(w);


        //Compare two String using equals method

        String exptitle,acttitle;
        exptitle="google";
        acttitle="www.google.com";

        //System.out.println(exptitle.equals(acttitle));
        //System.out.println(exptitle.equalsIgnoreCase(acttitle));

        System.out.println(acttitle.contains(exptitle));



        //arrays

        String[] cars={"car1","car2","car3","car4"};
        System.out.println(cars.length);
// Accessing elements in the array by using index
        System.out.println(cars[0]);
        System.out.println(cars[1]);
        System.out.println(cars[2]);
        System.out.println(cars[3]);

        cars[0]="vehicle";

        System.out.println("After Updating the value = "+ cars[0]);

        //int array

        int[] marks={20,59,38};
        System.out.println(marks.length);
        System.out.println(marks[0]);
        System.out.println(marks[1]);

        marks[1]=31;
        System.out.println(marks[1]);

        //cahracter array

        char[] course={'S','L','p'};

        System.out.println(course.length);
        System.out.println(course[1]);



        //arraylist syntax

        ArrayList<String>vehiclelist=new ArrayList<>();
        vehiclelist.add("vehicle1");
        vehiclelist.add("vehcile2");
        vehiclelist.add("vehicle3");
        System.out.println(vehiclelist.size());

        System.out.println(vehiclelist.get(1));
        System.out.println(vehiclelist.get(2));
        vehiclelist.set(2,"Toyota");
        System.out.println("After updating the vehicl3 list 3 index as 2 " +vehiclelist.get(2));

        //Object
        Object[] empdata={"srinivas",34,34555,true};

        System.out.println(empdata[0]);
        System.out.println(empdata[1]);
        System.out.println(empdata[2]);System.out.println(empdata[3]);



        int a =60;
        int b=50;

        if (a<b)
        {
            System.out.println("a is less than b");
        }

        if(a>b)
        {
            System.out.println("a is big");
        }else
        {
            System.out.println("a is not big");
        }


        String exptitle,actttitlee;
        exptitle="google";
        actttitlee="google";

        if (exptitle.equalsIgnoreCase(actttitlee))
        {
            System.out.println("Test pass");

        }else

            System.out.println("Test fail");

    }


        //scanner calss
String course;
        System.out.println("Enter course code");
        Scanner sc = new Scanner(System.in);
         course =sc.nextLine();

        System.out.println("Enter second course name");

        String b=sc.nextLine();

        if(course.equalsIgnoreCase(b))
        {
            System.out.println("test pass");

        }else {
            System.out.println("test fail");
        }



        System.out.println("Enter course code");
        String coursename;

        Scanner sc=new Scanner(System.in);
        coursename=sc.nextLine();


switch (coursename.toLowerCase())
{
    case "s" :
        System.out.println("selenium");
        break;
    case "p":
        System.out.println("python");
        break;

    default:
        System.out.println("No curse code is matched");

}


        //while loop

        int i=101;

        while(i<=100)
        {
            System.out.println(i);
            i++;
        }

        System.out.println("end of the while loop ");

        //do while loop
int y=101;
        do {
            System.out.println(y);
            y++;
        }
        while (y<=100);



        //print 1-100

        for(int i=1;i<=100;i++)
        {
            System.out.println(i);

        }

        //To print 100-1


        for(int i=100;i>=1;i--)
        {

            System.out.println(i);
        }

     // Script to print add numbers

     for(int i=1;i<=100;i=i+2)
     {

         System.out.println(i);
     }


        // accessing all element using for lop

        String[] bike={"pulasr","suzuki","tvs"};

        System.out.println(bike.length);

        for(int i=0;i< bike.length;i++)
        {
            System.out.println(bike[i]);

        }



        ArrayList<Integer>price=new ArrayList<>();
        price.add(1000);
        price.add(2000);
        price.add(3000);

        System.out.println(price.size());

        for(int i=0;i< price.size();i++)
        {
            System.out.println(price.get(i));

        }

        for(int pricebike:price)
        {

            System.out.println(pricebike);
        }
        //for loop to arraylist

*/
//for each loop array

        String[] soaps={"mysore","santoor","medimix"};

        System.out.println(soaps.length);

        for(String soap:soaps)
        {
            System.out.println(soap);

            if (soap.equalsIgnoreCase("santoor"))
            {
                System.out.println("Test pass");
                break;
            }else
            {
                System.out.println("Test fail");
            }

        }




    }



}
