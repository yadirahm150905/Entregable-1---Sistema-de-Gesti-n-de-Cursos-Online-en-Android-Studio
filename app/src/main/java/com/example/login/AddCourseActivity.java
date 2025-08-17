package com.example.login;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddCourseActivity extends AppCompatActivity {
    private EditText etTitulo, etDescripcion, etFechaInicio, etCosto;
    private Button btnGuardarCurso, btnSelectDate;
    private Calendar calendar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_course);

        initViews();
        calendar = Calendar.getInstance();
    }

    private void initViews() {
        etTitulo = findViewById(R.id.etTitulo);
        etDescripcion = findViewById(R.id.etDescripcion);
        etFechaInicio = findViewById(R.id.etFechaInicio);
        etCosto = findViewById(R.id.etCosto);
        btnGuardarCurso = findViewById(R.id.btnGuardarCurso);
        btnSelectDate = findViewById(R.id.btnSelectDate);

        btnSelectDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        btnGuardarCurso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveCourse();
            }
        });
    }

    private void showDatePicker() {
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        String selectedDate = year + "-" + String.format("%02d", (month + 1)) + "-" + String.format("%02d", dayOfMonth);
                        etFechaInicio.setText(selectedDate);
                    }
                }, year, month, day);
        datePickerDialog.show();
    }

    private void saveCourse() {
        String titulo = etTitulo.getText().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();
        String fechaInicio = etFechaInicio.getText().toString().trim();
        String costoStr = etCosto.getText().toString().trim();

        if (titulo.isEmpty() || descripcion.isEmpty() || fechaInicio.isEmpty() || costoStr.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double costo = Double.parseDouble(costoStr);

            ApiService apiService = RetrofitClient.getApiService();
            Map<String, String> courseData = new HashMap<>();
            courseData.put("titulo", titulo);
            courseData.put("descripcion", descripcion);
            courseData.put("fechaInicio", fechaInicio);
            courseData.put("costo", String.valueOf(costo));
            courseData.put("estado", "Activo");

            Call<CourseResponse> call = apiService.addCourse(courseData);
            call.enqueue(new Callback<CourseResponse>() {
                @Override
                public void onResponse(Call<CourseResponse> call, Response<CourseResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        CourseResponse courseResponse = response.body();
                        if (courseResponse.isSuccess()) {
                            Toast.makeText(AddCourseActivity.this, "Curso agregado exitosamente", Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(AddCourseActivity.this, courseResponse.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(AddCourseActivity.this, "Error al agregar curso", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<CourseResponse> call, Throwable t) {
                    Toast.makeText(AddCourseActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ingresa un costo válido", Toast.LENGTH_SHORT).show();
        }
    }
}