package com.example.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CoursesListActivity extends AppCompatActivity {
    private RecyclerView recyclerViewCourses;
    private CoursesAdapter coursesAdapter;
    private Button btnAddCourse;
    private List<Course> coursesList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_courses_list);

        initViews();
        setupRecyclerView();
        loadCourses();
    }

    private void initViews() {
        recyclerViewCourses = findViewById(R.id.recyclerViewCourses);
        btnAddCourse = findViewById(R.id.btnAddCourse);

        btnAddCourse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CoursesListActivity.this, AddCourseActivity.class);
                startActivity(intent);
            }
        });
    }

    private void setupRecyclerView() {
        coursesAdapter = new CoursesAdapter(coursesList, this);
        recyclerViewCourses.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewCourses.setAdapter(coursesAdapter);
    }

    private void loadCourses() {
        ApiService apiService = RetrofitClient.getApiService();
        Call<CourseResponse> call = apiService.getCourses();

        call.enqueue(new Callback<CourseResponse>() {
            @Override
            public void onResponse(Call<CourseResponse> call, Response<CourseResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    CourseResponse courseResponse = response.body();
                    if (courseResponse.isSuccess()) {
                        coursesList.clear();
                        coursesList.addAll(courseResponse.getCourses());
                        coursesAdapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(CoursesListActivity.this, courseResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(CoursesListActivity.this, "Error al cargar cursos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<CourseResponse> call, Throwable t) {
                Toast.makeText(CoursesListActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCourses(); // Recargar cursos cuando se regrese a esta actividad
    }
}