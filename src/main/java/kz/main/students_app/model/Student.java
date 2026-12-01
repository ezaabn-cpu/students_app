
package kz.main.students_app.model;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Student {

    private Integer id;
    private static Integer idAdd = 3;

    private String fullName;
    private double gpa;
    private String city;
    private String iin;

    private static List<Student> students = new ArrayList<>(
            List.of(
                    new Student(1, "abn eza", 3.1, "kzo", "071019554397"),
                    new Student(2, "abn era", 3.0, "shym", "071019554397")
            )
    );

    // GET ALL STUDENTS
    public static List<Student> getStudents() {
        return students;
    }

    // READ
    public static Student getStudentById(Integer id) {
        return students.stream()
                .filter(st -> st.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Student not found")
                );
    }

    // CREATE
    public static void addStudent(Student student) {
        student.setId(idAdd++);
        students.add(student);
    }

    // DELETE
    public static void deleteStudent(Integer id) {
        students.removeIf(st -> st.getId().equals(id));
    }

    // UPDATE
    public static void updateStudent(Student student) {
        for (Student st : students) {
            if (st.getId().equals(student.getId())) {
                st.setFullName(student.getFullName());
                st.setGpa(student.getGpa());
                st.setCity(student.getCity());
                st.setIin(student.getIin());
                return;
            }
        }

        throw new RuntimeException("Student not found");
    }
}


