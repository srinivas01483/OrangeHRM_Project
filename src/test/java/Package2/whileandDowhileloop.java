package Package2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class whileandDowhileloop {

    public static void  main (String[] args)
    {
/*
        String c;
        Scanner sc=new Scanner(System.in);
        System.out.println("Do you want to continue");
        c=sc.nextLine();

        while (c.equalsIgnoreCase("y"))
        {
            System.out.println("loop Execute");
            sc.nextLine();
            System.out.println("Do you want to continue");

        }
        System.out.println("End of the while loop");


        //for loop to print number sfrom 1-100

        for(int i=1;i<=100;i++)
        {
            System.out.println(i);

        }

//to print numbers from 100-1
        for(int j=100;j>=1;j--)
        {
            System.out.println(j);

        }


//to print odd numbers
        for(int k=1;k<=100;k=k+2)
        {
            System.out.println(k);
        }

        //Accessing all elments present in the array

        int[] marks={20,30,40,50,60};

        for(int i=0;i<=3;i++)
        {

            System.out.println(marks[i]);
        }


//Declaring ArrayLisst
        List<String>cars=new ArrayList<>();
        cars.add("car1");
        cars.add("car2");
        cars.add("car3");
        cars.add("car3");

        System.out.println(cars.size());

        for(int j=0;j< cars.size();j++)
        {
            System.out.println(cars.get(j));

        }

 */
        List<Integer>marks=new ArrayList<>();
        marks.add(30);
        marks.add(40);
        marks.add(50);
        marks.add(60);
        marks.add(70);
        System.out.println(marks.size());
        for(int i=0;i<marks.size();i++)
        {
            System.out.println(marks.get(i));
        }
    }
}
