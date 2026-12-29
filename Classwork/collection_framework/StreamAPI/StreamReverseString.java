package collection_framework.StreamAPI;

/**
 * Reverse a String using Stream API.
 * */
public class StreamReverseString {
    public static void main(String[] args) {
        String str = "Hello world";

//        reduce():- Is to combine multiple elements into a single result.
//         In simple words, reduce() takes multiple elements and reduces them to one value.

//        reduce(identity, accumulator) :-
//              - identity: Initial value of the reduction.
//              - accumulator: Logic used to combine the current result with the next element.

        String res = str.chars()
                    .mapToObj(c -> String.valueOf((char)c))
                    .reduce("", (a, b) -> b + a);

        System.out.println(res);

    }
}
