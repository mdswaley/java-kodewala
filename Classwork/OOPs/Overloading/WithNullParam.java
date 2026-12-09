package OOPs.Overloading;

public class WithNullParam {
    public static void main(String[] args) {
        A a = new A();
//        a.show(null);

//        To solve this need to typecast
        a.show((String) null);
    }
}



class A{
    void show(String s){
        System.out.println("String called..");
    }

    void show(StringBuilder sb){
        System.out.println("StringBuilder called..");
    }
}

// Q) Why does ambiguity occur?
//In Java:
//     - String is a class.
//     - StringBuilder is a class.
//     - Both are subclasses of Object.
//     - Neither String nor StringBuilder is a subclass of the other.
//  The null literal can be assigned to any reference type.

//  Therefore, Java cannot decide which overloaded method to invoke.
