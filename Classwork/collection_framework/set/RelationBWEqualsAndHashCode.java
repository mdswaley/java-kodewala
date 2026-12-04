package collection_framework.set;

public class RelationBWEqualsAndHashCode {
//    Contract Between equals() and hashCode()
    public static void main(String[] args) {
//        1. if 2 objects are meaningfully same/equals then hashCode mush be same.
        String s1 = "Hello";
        String s2 = "Hello";

        System.out.println(s1.equals(s2));
        System.out.println(s1.hashCode()+ " , "+s2.hashCode());

//        2. if 2 objects has same hashCode(JVM return same hashCode) then those objects may or may not be equal.
        String s3 = "Aa";
        String s4 = "BB";

        System.out.println(s3.equals(s4));
        System.out.println(s3.hashCode()+ " , "+s4.hashCode());
    }
}

// if you not maintain this contract. Then hashing based collection may not work as expected.
// --> uniqueness
// --> time complexity
// those may not function as exact we want.