package collection_framework.set.InterviewQuestions;

import java.util.HashSet;

/**
 * What if we override equals() not hashCode() and vise versa
  */

public class Main {
    public static void main(String[] args) {
        Client c1 = new Client("101", "Raaj", 24);
        Client c2 = new Client("102", "Abhishek", 25);
        Client c3 = new Client("103", "Deepak", 30);
        Client c4 = new Client("102", "Abhishek", 25);

//        STEP :- 1
//        if we do not override equals() in Client class. Then by default it uses
//        Object class equals() which check reference instead of content
        System.out.println(c2.equals(c4)); // false

        HashSet<Client> set = new HashSet<>();
        set.add(c1);
        set.add(c2);
        set.add(c3);
        set.add(c4);

        System.out.println(set.size()); // 4. bcz duplicate are allow (without equals() and hashCode() override)

//        STEP :- 2 (Override equals() not hashCode()) result :- Duplicate allow in different bucket index
//        if we override equals(). Then line 19 will return true. bcz now it will check Client actual content data
//        But still the set size is 4. That mean set allows duplicate element
//        where it allows :- In different bucket index. bcz we override equals() not hashCode().
//                           so by default set uses Object class hashCode().
//                  Since they are in different buckets, HashSet doesn't compare them using equals().
//                  Therefore, both objects can be stored.


//        STEP :- 3 (Override hashCode() not equals()) result :- Duplicate allow in same bucket index
//        if we override hasCode(). Then line 19 will return false. bcz by default Object class check reference
//        But still the set size is 4. That mean set allows duplicate element
//        where it allows :- In same bucket index. bcz we override hashCode() not equals().
//                          Therefore, both objects can be stored in the same bucket.


    }
}

class Client{
    String id;
    String name;
    int age;

    public Client(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

//    @Override
//    public boolean equals(Object obj){
//        Client client2 = (Client) obj;
//        return this.id.equals(client2.id) && this.name.equals(client2.name) && this.age == client2.age;
//    }

    @Override
    public int hashCode(){
       return this.id.hashCode() + this.name.hashCode() + this.age;
    }


}
