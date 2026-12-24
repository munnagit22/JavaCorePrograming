package streamString;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class CheckNonNumericString {
    public static void main(String[] args) {
        String input = "Nonnumeric8String";

        boolean isNonNumericStr = IntStream.rangeClosed(0, input.length() - 1)
                .allMatch(i -> Character.isAlphabetic(input.charAt(i)));
        System.out.println(isNonNumericStr);

        List<String> stringList= Arrays.asList("one", "2two", "three");

      List<String> result=  stringList.stream().filter(w->Character.isDigit(w.charAt(0))).toList();
      System.out.println(result);
    }
}
