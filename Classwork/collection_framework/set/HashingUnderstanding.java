package collection_framework.set;

public class HashingUnderstanding {
    public static void main(String[] args) {
        String city1 = "Chennai";
        String city2 = "Chennai";

//        Both city create same hashCode value
//        The String class overrides the hashCode() method from the Object class.
//        Its implementation calculates the hash code based on the content of the String.
//        Therefore, two String objects containing the same characters produce the same hash code.
        System.out.println(city1.hashCode());
        System.out.println(city2.hashCode());

//        hashCode method is in Object class
//        so each object create different hashCode value
        Person p1 = new Person();
        Person p2 = new Person();

        System.out.println(p1.hashCode());
        System.out.println(p2.hashCode());
    }
}

class Person{

}
