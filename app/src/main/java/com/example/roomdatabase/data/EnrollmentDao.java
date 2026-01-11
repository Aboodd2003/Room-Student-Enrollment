package com.example.roomdatabase.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.roomdatabase.Enrollment;

import java.util.List;

@Dao
public interface EnrollmentDao {

    @Insert
    long insert(Enrollment enrollment);

    @Delete
    int delete(Enrollment enrollment);

    @Query("SELECT * FROM enrollments ORDER BY enrollmentId DESC")
    LiveData<List<Enrollment>> getAllEnrollments();
}
