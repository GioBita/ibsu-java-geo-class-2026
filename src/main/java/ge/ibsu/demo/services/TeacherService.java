package ge.ibsu.demo.services;

import ge.ibsu.demo.dto.AddTeacher;
import ge.ibsu.demo.entities.Teacher;
import ge.ibsu.demo.repositories.TeacherRepository;
import jakarta.transaction.Transactional;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Transactional
    public Teacher saveTeacher(AddTeacher data) throws Exception {
        if (data.getSalary() == null || data.getSalary() <= 1000) {
            throw new BadRequestException("Salary must be greater than 1000");
        }

        Teacher teacher = new Teacher();
        teacher.setName(data.getName());
        teacher.setSubject(data.getSubject());
        teacher.setSalary(data.getSalary());

        return teacherRepository.save(teacher);
    }

    public List<Teacher> getTeachersWithSubjectStartingWithM() {
        return teacherRepository.findTeachersWithSubjectStartingWithM();
    }
}
