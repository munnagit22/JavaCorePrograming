package streamString.imutable;

import java.time.LocalDate;
import java.util.ArrayList;

import java.util.List;

public final class Student {

    private final int studentId;
    private final List<String> subject;
    private final LocalDate dob;

    Student(int studentId, List<String> subject, LocalDate dob) {
        this.studentId = studentId;
        this.subject = new ArrayList<>(subject);
        this.dob = dob;
    }
    public int getStudentId() {
        return studentId;
    }

    public List<String> getSubject() {
        return List.copyOf(subject);
    }

    public LocalDate getDob() {
        return dob;
    }

    @Override
    public String toString() {
        return "Student{" +
                "dob=" + dob +
                ", studentId=" + studentId +
                ", subject=" + subject +
                '}';
    }
}
