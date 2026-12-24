package streamString.imutable;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class TestImutable {

    public static void main(String[] args) {

        List<String> subjectList= List.of("math","English","physics");

        Student s=new Student(123,subjectList, LocalDate.of(1999, 2, 2));
        System.out.println("Student Information=>"+ s.toString());


    }
}
