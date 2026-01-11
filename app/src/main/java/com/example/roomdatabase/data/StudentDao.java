package com.example.roomdatabase.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.roomdatabase.Student;

import java.util.List;

@Dao
public interface StudentDao {

    @Insert
    long insert(Student student);

    @Delete
    int delete(Student student);

    @Query("SELECT * FROM students ORDER BY studentId DESC")
    LiveData<List<Student>> getAllStudents();
}
