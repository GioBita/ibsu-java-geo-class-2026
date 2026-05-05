package ge.ibsu.demo.controllers;

import ge.ibsu.demo.dto.AddTeacher;
import ge.ibsu.demo.entities.Teacher;
import ge.ibsu.demo.services.TeacherService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping("/add")
    public Teacher add(@RequestBody AddTeacher addTeacher) throws Exception {
        return teacherService.saveTeacher(addTeacher);
    }

    @GetMapping("/subject-m")
    public List<Teacher> getTeachersWithSubjectM() {
        return teacherService.getTeachersWithSubjectStartingWithM();
    }
}
