package OOPs.Overriding;

public class CovariantReturnType {
    public static void main(String[] args) {

    }
}

class Animal{

}

class Dog extends Animal{}

class Cat{}

class Parent1{

    Animal getObject(){
        System.out.println("Parent method");
        return new Animal();
    }
}

// Here we can change return type while overriding.
// This is valid. BCZ Dog class in type of Animal.
class Child1 extends Parent1{

    @Override
    Dog getObject(){
        return new Dog();
    }
}

// Here we cannot return Cat object. BCZ Cat class is not type of Animal.
class Child2 extends Parent1{

//    @Override
//    Cat getObject(){
//        return new Cat();
//    }
}
