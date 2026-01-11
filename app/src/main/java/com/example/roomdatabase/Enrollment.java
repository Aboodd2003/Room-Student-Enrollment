package com.example.roomdatabase;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "enrollments",
        foreignKeys = {
                @ForeignKey(
                        entity = Student.class,
                        parentColumns = "studentId",
                        childColumns = "studentId",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = Course.class,
                        parentColumns = "courseId",
                        childColumns = "courseId",
                        onDelete = ForeignKey.CASCADE
                )
        },
        indices = {@Index("studentId"), @Index("courseId")}
)
public class Enrollment {

    @PrimaryKey(autoGenerate = true)
    public int enrollmentId;

    public int studentId;
    public int courseId;
    public String enrollmentDate;

    public Enrollment(int studentId, int courseId, String enrollmentDate) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
    }
}
