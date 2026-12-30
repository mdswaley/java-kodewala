package collection_framework.StreamAPI;

/**
 * Find second non-repeating char from the given string
 * */
public class StreamFind2ndNonRepeatingChar {
    public static void main(String[] args) {
        String s = "swiss";

       s.chars()
               .mapToObj(c -> (char) c)
               .filter(c -> s.indexOf(c) == s.lastIndexOf(c))
               .skip(1).limit(1).forEach(p -> System.out.println(p));
    }
}
