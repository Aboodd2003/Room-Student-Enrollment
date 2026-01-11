package com.example.roomdatabase.data;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.roomdatabase.Course;
import com.example.roomdatabase.Enrollment;
import com.example.roomdatabase.Student;

import java.util.List;

public class MainViewModel extends AndroidViewModel {

    private final StudentRepository repository;

    public MainViewModel(@NonNull Application application) {
        super(application);
        repository = new StudentRepository(application);
    }

    public LiveData<List<Student>> getStudents() {
        return repository.getAllStudents();
    }

    public LiveData<List<Course>> getCourses() {
        return repository.getAllCourses();
    }

    public LiveData<List<Enrollment>> getEnrollments() {
        return repository.getAllEnrollments();
    }

    public void addStudent(Student s) {
        repository.insertStudent(s);
    }

    public void addCourse(Course c) {
        repository.insertCourse(c);
    }

    public void addEnrollment(Enrollment e) {
        repository.insertEnrollment(e);
    }
}
