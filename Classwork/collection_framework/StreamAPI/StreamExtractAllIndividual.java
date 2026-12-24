package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Given a list of sentences, extract all individual words.
 * */
public class StreamExtractAllIndividual {
    public static void main(String[] args) {
        List<String> list =  Arrays.asList(
                "Java is powerful",
                "Stream API is useful"
        );

        list.stream()
                .flatMap(sen -> Arrays.asList(sen.split(" ")).stream()) // flatMap() converts each sentence into
                // a stream of words and combines all those streams into one stream.
                .forEach(p -> System.out.println(p));
    }
}

// "Java is powerful" → [Java, is, powerful]
//
//"Stream API is useful" → [Stream, API, is, useful]
//
//flatMap() :- [Java, is, powerful, Stream, API, is, useful]
