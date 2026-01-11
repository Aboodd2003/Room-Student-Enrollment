package com.example.roomdatabase;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.roomdatabase.data.MainViewModel;
import com.example.roomdatabase.ui.CourseAdapter;
import com.example.roomdatabase.ui.EnrollmentAdapter;
import com.example.roomdatabase.ui.StudentAdapter;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private MainViewModel vm;

    private EditText etStudentName, etStudentEmail;
    private EditText etCourseName, etCreditHours;
    private EditText etStudentId, etCourseId;

    private StudentAdapter studentAdapter;
    private CourseAdapter courseAdapter;
    private EnrollmentAdapter enrollmentAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        vm = new ViewModelProvider(this).get(MainViewModel.class);

        // Inputs
        etStudentName = findViewById(R.id.etStudentName);
        etStudentEmail = findViewById(R.id.etStudentEmail);

        etCourseName = findViewById(R.id.etCourseName);
        etCreditHours = findViewById(R.id.etCreditHours);

        etStudentId = findViewById(R.id.etStudentId);
        etCourseId = findViewById(R.id.etCourseId);

        // Buttons
        Button btnAddStudent = findViewById(R.id.btnAddStudent);
        Button btnAddCourse = findViewById(R.id.btnAddCourse);
        Button btnEnroll = findViewById(R.id.btnEnroll);

        // RecyclerViews
        RecyclerView rvStudents = findViewById(R.id.rvStudents);
        RecyclerView rvCourses = findViewById(R.id.rvCourses);
        RecyclerView rvEnrollments = findViewById(R.id.rvEnrollments);

        studentAdapter = new StudentAdapter();
        courseAdapter = new CourseAdapter();
        enrollmentAdapter = new EnrollmentAdapter();

        rvStudents.setLayoutManager(new LinearLayoutManager(this));
        rvCourses.setLayoutManager(new LinearLayoutManager(this));
        rvEnrollments.setLayoutManager(new LinearLayoutManager(this));

        rvStudents.setAdapter(studentAdapter);
        rvCourses.setAdapter(courseAdapter);
        rvEnrollments.setAdapter(enrollmentAdapter);

        // Observe data from Room
        vm.getStudents().observe(this, studentAdapter::submitList);
        vm.getCourses().observe(this, courseAdapter::submitList);
        vm.getEnrollments().observe(this, enrollmentAdapter::submitList);

        // Add Student
        btnAddStudent.setOnClickListener(v -> {
            String name = etStudentName.getText().toString().trim();
            String email = etStudentEmail.getText().toString().trim();

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email)) {
                Toast.makeText(this, "أدخل اسم الطالب والإيميل", Toast.LENGTH_SHORT).show();
                return;
            }

            vm.addStudent(new Student(name, email));
            etStudentName.setText("");
            etStudentEmail.setText("");
            Toast.makeText(this, "تمت إضافة الطالب ✅", Toast.LENGTH_SHORT).show();
        });

        // Add Course
        btnAddCourse.setOnClickListener(v -> {
            String courseName = etCourseName.getText().toString().trim();
            String hoursStr = etCreditHours.getText().toString().trim();

            if (TextUtils.isEmpty(courseName) || TextUtils.isEmpty(hoursStr)) {
                Toast.makeText(this, "أدخل اسم المادة وعدد الساعات", Toast.LENGTH_SHORT).show();
                return;
            }

            int hours;
            try {
                hours = Integer.parseInt(hoursStr);
            } catch (Exception e) {
                Toast.makeText(this, "عدد الساعات غير صحيح", Toast.LENGTH_SHORT).show();
                return;
            }

            vm.addCourse(new Course(courseName, hours));
            etCourseName.setText("");
            etCreditHours.setText("");
            Toast.makeText(this, "تمت إضافة المادة ✅", Toast.LENGTH_SHORT).show();
        });

        // Enroll
        btnEnroll.setOnClickListener(v -> {
            String sId = etStudentId.getText().toString().trim();
            String cId = etCourseId.getText().toString().trim();

            if (TextUtils.isEmpty(sId) || TextUtils.isEmpty(cId)) {
                Toast.makeText(this, "أدخل Student ID و Course ID", Toast.LENGTH_SHORT).show();
                return;
            }

            int studentId, courseId;
            try {
                studentId = Integer.parseInt(sId);
                courseId = Integer.parseInt(cId);
            } catch (Exception e) {
                Toast.makeText(this, "الأرقام غير صحيحة", Toast.LENGTH_SHORT).show();
                return;
            }

            String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
            vm.addEnrollment(new Enrollment(studentId, courseId, date));

            etStudentId.setText("");
            etCourseId.setText("");
            Toast.makeText(this, "تم التسجيل ✅", Toast.LENGTH_SHORT).show();
        });
    }
}
