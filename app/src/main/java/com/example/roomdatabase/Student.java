package com.example.roomdatabase;

import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "students",
        indices = {@Index(value = {"email"}, unique = true)}
)
public class Student {

    @PrimaryKey(autoGenerate = true)
    public int studentId;

    public String name;
    public String email;

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }
}

