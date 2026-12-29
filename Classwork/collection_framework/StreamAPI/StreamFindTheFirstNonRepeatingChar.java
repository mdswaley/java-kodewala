package collection_framework.StreamAPI;

/**
 * Find the first non-repeating character from the given String.
 * */
public class StreamFindTheFirstNonRepeatingChar {
    public static void main(String[] args) {
        String name = "swiss";

//        using for-loop
        for (int i=0;i<name.length();i++){
            char ch = name.charAt(i);

            if (name.indexOf(ch) == name.lastIndexOf(ch)){
                System.out.println(ch);
                break;
            }
        }

//        Using Stream api
        Character res = name.chars()
                .mapToObj(c -> (char) c)
                .filter(ch -> name.indexOf(ch) == name.lastIndexOf(ch))
                .findFirst().get();

        System.out.println(res);
    }
}
