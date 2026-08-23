package Package2;

public class DataTypes {
    public static void main (String[] args)
    {

        //Declare Variables
        byte age=34;
        short marks=100;
        int salary=1500000;
        long mobile_num=900018990;
        System.out.println("print the Data "+age+ " " +marks+ " "+salary+ " " +mobile_num);

        //Declare Real numbers

        float x=0.01234f;
        double y=10.25d;
        double z=20.25;
        System.out.println(+x+ " "+y+ " "+z);
        System.out.println(x+y);

        //Declare Boolean

        boolean isworking =true;
        System.out.println(isworking);

        char gender='M';
        System.out.println(gender);

        //to find length of the string
        String name="srinivas";
        System.out.println(name.length());

        //Capturing charat  position
        String str="murali";
        char c=str.charAt(3);
        System.out.println(c);

//Convert String lowercase to UpperCase

        String str1="Qedge";
        System.out.println(str1.toLowerCase());

        String str2="QEDGE";
        System.out.println(str2.toUpperCase());

        //Compare two String using Equal method
        String acttitle,exptitle;
        acttitle="Gmail";
        exptitle="gmail";

        System.out.println(acttitle.equals(exptitle));  ////output=false;



        //Compare two Strings using Equal ignore Case method
        System.out.println(acttitle.equalsIgnoreCase(exptitle));  //output=true;


        //Check String contains Another String in the url

        String expectdurl,acturl;

        expectdurl="gmail";
        acturl="https://www.gmailgoogle.com";
        System.out.println(acturl.contains(expectdurl));  //output=true;









    }

}
