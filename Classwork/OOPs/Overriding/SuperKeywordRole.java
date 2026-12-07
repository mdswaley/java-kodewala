package OOPs.Overriding;

public class SuperKeywordRole {
    public static void main(String[] args) {
        Parent p1 = new Child();
        p1.m1();
    }
}

class Parent{

    public Parent(){
        System.out.println("Parent constructor called...");
    }
    void m1(){
        System.out.println("Parent ... m1()");
    }
}

class Child extends Parent{
    public Child(){
        super(); // call parent class constructor
        super.m1(); // super keyword to call parent class methods
        System.out.println("Child constructor called...");
    }
    void m2(){
        System.out.println("Child ... m2()");
    }
}
