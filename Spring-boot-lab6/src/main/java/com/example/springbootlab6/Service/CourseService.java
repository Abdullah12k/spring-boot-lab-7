package com.example.springbootlab6.Service;

import com.example.springbootlab6.Model.Course;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

@Service
public class CourseService {
    private final ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> getCourses() { return courses; }

    public void addCourse(Course course) { courses.add(course); }

    public boolean updateCourse(String id, Course course) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                courses.set(i, course);
                return true;
            }
        }
        return false;
    }

    public boolean deleteCourse(String id) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                courses.remove(i);
                return true;
            }
        }
        return false;
    }

    public int getTotalHours(String dept) {
        int total = 0;
        for (Course c : courses) {
            if (c.getDepartment().equalsIgnoreCase(dept)) {
                total += c.getCreditHours();
            }
        }
        return total;
    }

    public ArrayList<Course> getCoursesByTeacher(String teacherId) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getTeacherId().equals(teacherId)) {
                result.add(c);
            }
        }
        return result;
    }
    public boolean updateTeacher(String courseId, String newTeacherId) {
        for (Course c : courses) {
            if (c.getId().equals(courseId)) {
                c.setTeacherId(newTeacherId);
                return true;
            }
        }
        return false;
    }
    public boolean changeDepartment(String id, String newDept) {
        for (Course c : courses) {
            if (c.getId().equals(id)) {
                c.setDepartment(newDept);
                return true;
            }
        }
        return false;
    }
}