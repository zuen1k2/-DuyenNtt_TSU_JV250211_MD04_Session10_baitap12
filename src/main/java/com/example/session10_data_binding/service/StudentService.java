package com.example.session10_data_binding.service;

import com.example.session10_data_binding.model.entity.Student;
import com.example.session10_data_binding.model.dto.StudentDTO;
import com.example.session10_data_binding.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;
    public List<Student> findAll() {
        return studentRepository.getStudents();
    }
    public Student findById(Long id) {
        return studentRepository.findById(id);
    }
    public  Student convertStudentDTOToStudent(StudentDTO studentDTO) {
        return Student.builder()
                .studentName(studentDTO.getStudentName())
                .ageMark(studentDTO.getAgeMark())
                .isStudying(studentDTO.getIsStudying())
                .email(studentDTO.getEmail())
                .build();
    }
    public boolean saveStudent(StudentDTO studentDTO) {
       Student student = convertStudentDTOToStudent(studentDTO);
        return studentRepository.saveStudent(student);
    }
    public boolean updateStudent(Long id,StudentDTO studentDTO) {
        Student student = convertStudentDTOToStudent(studentDTO);
        student.setId(id);
        return studentRepository.saveStudent(student);
    }
    public String deleteStudentById(Long id) {
        Student student = findById(id);
        if (student != null) {
            if (student.getIsStudying()){
                return "Không thể xóa học sinh đang học !";
            }else {
                studentRepository.deleteStudentById(id);
                return "Xóa học sinh thành công !";
            }
        }else {
            return "Không tìm thấy học sinh  !";
        }
    }

}
