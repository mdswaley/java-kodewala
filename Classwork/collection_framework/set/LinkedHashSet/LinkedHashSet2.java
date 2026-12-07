package collection_framework.set.LinkedHashSet;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSet2 {
    public static void main(String[] args) {
        Set<Customer> set = new LinkedHashSet<>();

        set.add(new Customer("Raaj"));
        set.add(new Customer("MD"));
        set.add(new Customer("Raaj"));

        System.out.println(set.size());
    }
}

// Same contract follow for equals and hashCode method
// need to override both to maintain uniqueness
class Customer{
    String name;

    public Customer(String name){
        this.name = name;
    }

    @Override
    public boolean equals(Object obj){
        Customer cus = (Customer) obj;

        return this.name.equals(cus.name);
    }

    @Override
    public int hashCode(){
        return this.name.hashCode();
    }

}
