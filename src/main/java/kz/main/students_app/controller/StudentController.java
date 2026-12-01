
package kz.main.students_app.controller;

import kz.main.students_app.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentController {

    // READ ALL STUDENTS
    @GetMapping("/")
    public String getStudents(Model model) {
        model.addAttribute("students", Student.getStudents());
        return "index";
    }

    // READ ONE STUDENT
    @GetMapping("/details")
    public String detailsPage(@RequestParam Integer id, Model model) {
        model.addAttribute("student", Student.getStudentById(id));
        return "details";
    }

    // OPEN ADD PAGE
    @GetMapping("/add-student")
    public String addStudent() {
        return "add-page";
    }

    // SAVE NEW STUDENT
    @PostMapping("/add-student")
    public String saveStudent(Student student) {
        Student.addStudent(student);
        return "redirect:/";
    }

    // UPDATE STUDENT
    @PostMapping("/update-student")
    public String updateStudent(Student student) {
        Student.updateStudent(student);
        return "redirect:/";
    }

    // DELETE STUDENT
    @PostMapping("/delete-student")
    public String deleteStudent(@RequestParam Integer id) {
        Student.deleteStudent(id);
        return "redirect:/";
    }
}
