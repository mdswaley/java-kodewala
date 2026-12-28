package collection_framework.StreamAPI.Groupingby;

public class StreamStringConvertToCharObj {
    public static void main(String[] args) {
        String s = "Hello";

//        s.chars() -> will give you ascii values of the characters
        s.chars().forEach(p -> System.out.println(p));

//      mapToObj() -> convert character stream
        s.chars().mapToObj(c -> (char) c);
    }
}
