package com.example.roomdatabase.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.roomdatabase.Course;

import java.util.List;

@Dao
public interface CourseDao {

    @Insert
    long insert(Course course);

    @Delete
    int delete(Course course);

    @Query("SELECT * FROM courses ORDER BY courseId DESC")
    LiveData<List<Course>> getAllCourses();
}
