import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Student> students =
                StudentLoader.loadStudents("studentsGroup6.txt");


        System.out.println("Students with grade 5:");
        students.stream()
                .filter(s -> s.getScore() == 5)
                .forEach(System.out::println);


        double average = students.stream()
                .mapToDouble(Student::getScore)
                .average()
                .orElse(0);

        System.out.println("Average score: " + average);


        long count = students.stream()
                .filter(s -> s.getScore() == 5)
                .count();

        System.out.println("Number of students with grade 5: " + count);
    }
}
