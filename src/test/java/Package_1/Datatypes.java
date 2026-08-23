package Package_1;

public class Datatypes {
    public static void main (String[] args)
    {
        byte age=25;
        short marks=100;
        int mobile_num=900018990;
        long turnover=100000000;
        char gender='M';
        boolean isworking=true;
        float x=12.3f;
        double y=0.00123;
        System.out.println(age+" " +marks+" " +mobile_num+" "+gender+" "+isworking+" "+x+" "+y+" "+turnover+ " Data fetched Suucessfully");

//Counting no.of character in a String using length
        String str="srinivas";
        System.out.println(str.length());

        //Capturing charcter position using CharAt()

        char c=str.charAt(0);
        System.out.println(c);
        //tolower case and uppercase

        System.out.println(str.toLowerCase());
        System.out.println(str.toUpperCase());

        //comparing two Strings using Equals

        String s1,s2;
        s1="Automation";
        s2="automation";
        System.out.println(s1.equals(s2));
        System.out.println(s1.equalsIgnoreCase(s2));

        //chaeck String contains another String or not using Contains method

        String exptitle="helloworld";
        String acttitle ="https://www.helloworld.com";

        System.out.println(acttitle.contains(acttitle));



    }
}
