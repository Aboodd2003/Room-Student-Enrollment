package com.example.roomdatabase.data;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.roomdatabase.Course;
import com.example.roomdatabase.Enrollment;
import com.example.roomdatabase.Student;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class StudentRepository {

    private final StudentDao studentDao;
    private final CourseDao courseDao;
    private final EnrollmentDao enrollmentDao;

    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public StudentRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        studentDao = db.studentDao();
        courseDao = db.courseDao();
        enrollmentDao = db.enrollmentDao();
    }

    // ✅ REQUIRED BY MainViewModel
    public LiveData<List<Student>> getAllStudents() {
        return studentDao.getAllStudents();
    }

    public LiveData<List<Course>> getAllCourses() {
        return courseDao.getAllCourses();
    }

    public LiveData<List<Enrollment>> getAllEnrollments() {
        return enrollmentDao.getAllEnrollments();
    }

    // Inserts
    public void insertStudent(Student student) {
        executor.execute(() -> studentDao.insert(student));
    }

    public void insertCourse(Course course) {
        executor.execute(() -> courseDao.insert(course));
    }

    public void insertEnrollment(Enrollment enrollment) {
        executor.execute(() -> enrollmentDao.insert(enrollment));
    }
}
