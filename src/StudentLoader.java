import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StudentLoader {

    public static List<Student> loadStudents(String filePath) {

        List<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.trim().split("\\s+");

                if (data.length == 3) {
                    students.add(new Student(
                            data[0],
                            data[1],
                            Double.parseDouble(data[2])
                    ));
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return students;
    }
}
