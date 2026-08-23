package Package2;

import java.util.ArrayList;

public class Arrays {

    public static void main (String[] args)
    {

        //Decalring String Array
        String[] vehicles={"vehicle1","vehicle2","vehicle3","vehicle4"};
        System.out.println(vehicles.length);
        System.out.println(vehicles[0]);
        System.out.println(vehicles[1]);
        System.out.println(vehicles[2]);
        System.out.println(vehicles[3]);

        //Replacing Exising Element using Arrayindex[0]
        vehicles[3]="vehicle50";
        System.out.println(vehicles[3]);
//declaring interger Array
        int[] marks={40,50,60,70,80,90};
        System.out.println(marks.length);
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);
        System.out.println(marks[5]);

        marks[0]=100;
        System.out.println(marks[0]);

        //declaring char array
        char[] course={'P','J','S','K'};
        System.out.println(course[0]);
        System.out.println(course[1]);
        System.out.println(course[2]);

        //Declaring Arraylist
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

        //Arraylist replace Existing field
        carlist.set(0,"car10");
        System.out.println(carlist.get(0));

        //Arraylist to store Integers
        ArrayList<Integer> emarks=new ArrayList<>();
        emarks.add(30);
        emarks.add(50);
        emarks.add(60);
        emarks.add(70);
        System.out.println(emarks.get(0));
        System.out.println(emarks.get(1));
        System.out.println(emarks.get(2));
        System.out.println(emarks.get(3));


    Object[] Data={"Srinivas","Department",'M',40000};
        System.out.println(Data[0]);
        System.out.println(Data[1]);
        System.out.println(Data[2]);
        System.out.println(Data[3]);

        System.out.println(Data.length);



    }

}
