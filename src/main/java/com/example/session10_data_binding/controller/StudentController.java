package com.example.session10_data_binding.controller;

import com.example.session10_data_binding.model.Student;
import com.example.session10_data_binding.model.dto.StudentDTO;
import com.example.session10_data_binding.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping
    public String showAllStudents(Model model) {
        List<Student> students = studentService.findAll();
        model.addAttribute("students", students);
        return "studentList";
    }
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        String rs = studentService.deleteStudentById(id);
        redirectAttributes.addFlashAttribute("message", rs);
        return "redirect:/students";
    }
    @GetMapping("/add")
    public String addStudent(Model model) {
        model.addAttribute("student", new StudentDTO());
        return "addStudent";
    }
    @PostMapping ("/add")
    public String addStudent(@Valid @ModelAttribute ("student")StudentDTO studentDTO, BindingResult bindingResult,
                             RedirectAttributes redirectAttribute, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("student", studentDTO);
            return "addStudent";
        }
        boolean rs = studentService.saveStudent(studentDTO);
        if (rs) {
            redirectAttribute.addFlashAttribute("message","Student added successfully");
        } else {
            redirectAttribute.addFlashAttribute("message","Student added failed");
        }
        return "redirect:/students";
    }

    @GetMapping ("/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {
        Student student = studentService.findById(id);
        model.addAttribute("student", student);
        return "editStudent";
    }
    @PostMapping ("/edit/{id}")
    public String updateStudent (@PathVariable Long id, @Valid @ModelAttribute ("student") StudentDTO studentDTO,
                                 BindingResult bindingResult, RedirectAttributes redirectAttribute, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("student", studentDTO);
            return "editStudent";
        }
        boolean rs = studentService.updateStudent(id, studentDTO);
        if (rs) {
            redirectAttribute.addFlashAttribute("message","Student updated successfully");
        }else  {
            redirectAttribute.addFlashAttribute("message","Student updated failed");
        }
        return "redirect:/students";
    }
}
