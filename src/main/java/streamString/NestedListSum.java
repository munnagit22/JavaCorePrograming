package streamString;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class NestedListSum {
    public static void main(String[] args) {


        // find the sum of each list within nested of list.

        List<List<Integer>> numberList = List.of(List.of(2, 4, 6), List.of(8, 9, 1));

        List<Integer> sumofList = numberList.stream().map(list -> list.stream()
                .mapToInt(Integer::intValue).sum()).toList();

        System.out.println(numberList);
        System.out.println("sum of each list number=>" + sumofList);


        Map<List<Integer>,Integer> result=  numberList.stream().collect(Collectors.toMap(list->list,
                list->list.stream().mapToInt(Integer::intValue).sum()));
        System.out.println("sum of each list number=>"+result);
        
    }

}
