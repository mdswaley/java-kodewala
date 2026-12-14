package collection_framework.Map.TreeMap;

import java.util.TreeMap;

public class TreeMap1 {
    public static void main(String[] args) {
        TreeMap<Employee, String> map = new TreeMap<>();

        map.put(new Employee(101), "Raaj");
        map.put(new Employee(102), "Rohit");
        map.put(new Employee(103), "Bob");
        map.put(new Employee(104), "Alish");
        map.put(new Employee(103), "Hardik");

        System.out.println(map);
    }
}

class Employee implements Comparable<Employee>{
    int id;

    public Employee(int id){
        this.id = id;
    }

    @Override
    public int compareTo(Employee o) {
        return Integer.compare(this.id, o.id);
    }

    @Override
    public String toString(){
        return this.id+" ";
    }
}
