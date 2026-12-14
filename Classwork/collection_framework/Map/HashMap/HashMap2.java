package collection_framework.Map.HashMap;

import java.util.HashMap;
import java.util.Map;

public class HashMap2 {
    public static void main(String[] args) {
        Map<Employee, String> map = new HashMap<>();

        Employee e1 = new Employee(10);

        map.put(e1, "Java"); // store e1.id = 10

        e1.id = 20; // update e1.id = 20

        System.out.println(map.get(e1)); // get for e1 = 20. But stored e1 = 10. So, null
        System.out.println(map.containsKey(e1)); // check for e1 = 20. So, false
        System.out.println(map.size()); // 1. e1 = 10 stored
    }
}

class Employee{
    int id;

    public Employee(int id){
        this.id = id;
    }

    @Override
    public int hashCode(){
        return id;
    }

    @Override
    public boolean equals(Object obj){
        return obj instanceof Employee e && this.id == e.id;
    }
}

// obj instanceof Employee e → Checks the object type and creates a reference e.
