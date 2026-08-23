package Package2;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class foreach {

    public static void main (String[] args)
    {
        List<String>vehicle=new ArrayList<>();
        vehicle.add("vehicle1");
        vehicle.add("vehicle2");
        vehicle.add("vehicle3");
        vehicle.add("vehicle4");

        System.out.println(vehicle.size());

        for(String vehicles:vehicle)
        {
            System.out.println(vehicles);

            if(vehicles.equalsIgnoreCase("vehicle1"))
            {
                break;
            }
        }


        //Script access to all element using integer for each loop
        List<Character>course=new ArrayList<>();
        course.add('s');
        course.add('c');
        course.add('d');
        course.add('h');

        System.out.println(course.size());
        for(Character data:course);
        {
            char data = 0;
            System.out.println(data);


        }



    }
}
