package collection_framework.set;

import java.util.HashSet;
// Introduce in java 1.8
// feature called Treeify

//  when hash collision occurred at a particular index more than 8 times
//  Then your LinkedList got converted into TreeNode or Balance tree

// Criteria :- - Minimum capacity of HashSet should be 64
//             - Collision should occur at a particular index more than 8 times

// If Treeify is not there
//     - If hash collision occurred more than 8 time in a particular index.
//     - Then search operation TC will increase O(1) --> O(n)

// Why they add Treeify feature :- To improve the read operation or search operation

// NOTE :- After converting LinkedList to TreeNode the TC for search operation will be O(log n).

// Suppose :-
//     - when you have requirement to remove some data from set and few of the data are removed from
//                  hash Collision when the number of data decrease from 9 --> less than 6 at particular indexed.
//     - Then in this case again TreeNode got converted back to LinkedList.
//     - which is known as Untreeification (TreeNode ---> LinkedList).
//     - Treeification (LinkedList --> TreeNode).
public class TreeifyInJava8 {
    public static void main(String[] args) {
        Customer c1 = new Customer("cus1");
        Customer c2 = new Customer("cus2");
        Customer c3 = new Customer("cus3");
        Customer c4 = new Customer("cus4");
        Customer c5 = new Customer("cus5");
        Customer c6 = new Customer("cus6");
        Customer c7 = new Customer("cus7");
        Customer c8 = new Customer("cus8");
        Customer c9 = new Customer("cus9");

        HashSet<Customer> set = new HashSet<>(64); // Mini capacity

        set.add(c1);
        set.add(c2);
        set.add(c3);
        set.add(c4);
        set.add(c5);
        set.add(c6);
        set.add(c7);
        set.add(c8);
        set.add(c9);

        System.out.println(set);

    }
}

class Customer{
    String name;

    public Customer(String name){
        this.name = name;
    }

    @Override
    public int hashCode(){
        return 100;
    }

    @Override
    public String toString(){
        return name;
    }
}
