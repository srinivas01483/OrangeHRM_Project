package Package_1;

public class Dog extends animal{
    void bark()
    {

        System.out.println("dog is barking");
    }


    public static void main(String[] args){

        Dog d=new Dog();
                d.eating();
        d.bark();
        System.out.println(d.colour);//inheritated field

    }

}
