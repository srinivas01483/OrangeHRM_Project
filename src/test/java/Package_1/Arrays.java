package Package_1;

import javax.swing.*;
import java.util.ArrayList;

public class Arrays {

    public static void main (String[] args)
    {
        String[] cars={"car1","car2","car3","car4"};
        System.out.println(cars[0]);
        System.out.println(cars[1]);
        System.out.println(cars[2]);
        System.out.println(cars[3]);

        System.out.println(cars.length);

        //int

        int[] marks={30,40,50,60,70,80};
        System.out.println(marks.length);
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);
        System.out.println(marks[5]);

        char[] coursecode={'j','p','s'};
        System.out.println(coursecode.length);
        System.out.println(coursecode[0]);
        System.out.println(coursecode[1]);
        System.out.println(coursecode[2]);


        //Create Arraylist
        ArrayList<String>carlist=new ArrayList<>();
        carlist.add("car1");
        carlist.add("car2");
        carlist.add("car3");
        carlist.add("car4");
        System.out.println(carlist.size());
        System.out.println(carlist.get(0));
        System.out.println(carlist.get(1));
        System.out.println(carlist.get(2));
        System.out.println(carlist.get(3));

        carlist.set(0,"new car");
        System.out.println(carlist.get(0));

        ArrayList<Integer>markslist=new ArrayList<>();
        markslist.add(50);
        markslist.add(60);
        markslist.add(70);
        markslist.add(80);
        System.out.println(markslist.size());
        System.out.println(markslist.get(0));
        System.out.println(markslist.get(1));
        System.out.println(markslist.get(2));
        System.out.println(markslist.get(3));

        markslist.set(1,300);
        System.out.println(markslist.get(1));

        //Char Arraylist

        ArrayList<Character>c=new ArrayList<>();
        c.add('m');
        c.add('f');
        c.add('t');

        System.out.println(c.get(0));
        System.out.println(c.get(1));
        System.out.println(c.get(2));

        Object[] empdata={"srinivas","Designation",40000,'m'};
        System.out.println(empdata[0]);
        System.out.println(empdata[1]);
        System.out.println(empdata[2]);
        System.out.println(empdata[3]);
        }
}
