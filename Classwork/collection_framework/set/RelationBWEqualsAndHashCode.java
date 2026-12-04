package collection_framework.set;

public class RelationBWEqualsAndHashCode {

    public static void main(String[] args) {
//        1. if 2 objects are meaningfully
//        same/equals then hashCode mush be same.
        String s1 = "Hello";
        String s2 = "Hello";

        System.out.println(s1.equals(s2));
        System.out.println(s1.hashCode()+ " , "+s2.hashCode());


    }
}