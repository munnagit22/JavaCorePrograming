package streamString;

/*
Given an array of positive integers and a target integer,
return the indices of two elements that sum to the target or [-1, -1] if no such pair exists.
 */

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class TwoSum {


    public static List<Integer> findTaskPairForSlot(List<Integer> taskDurations, int slotLength) {
        // Write your code here


        for(int index=0;index<taskDurations.size();index++)
        {
            for(int index2=index+1;index2<taskDurations.size();index2++){

                if(taskDurations.get(index)+taskDurations.get(index2)==slotLength){
                    return List.of(index,index2);
                }
            }

        }
        return List.of(-1,-1);

    }




    public static void main(String[] args) {
        List<Integer> numList = List.of(2, 7, 4, 6);
        int target = 97;
        int sum = 0;
        List<Integer> taskPairForSlot = findTaskPairForSlot(numList, target);
        System.out.println(taskPairForSlot);

    }
}
