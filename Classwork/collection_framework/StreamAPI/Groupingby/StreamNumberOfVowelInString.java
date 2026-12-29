package collection_framework.StreamAPI.Groupingby;


/**
 * Count the number of vowels in a String using chars() and mapToObj().
 * */
public class StreamNumberOfVowelInString {
    public static void main(String[] args) {
        String str = "ajayrohanelish";

        String upStr = str.toLowerCase();

        long res = upStr.chars()
                .mapToObj(c -> (char) c)
                .distinct()
                .filter(c -> c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
                .count();

        System.out.println(res);


    }
}
