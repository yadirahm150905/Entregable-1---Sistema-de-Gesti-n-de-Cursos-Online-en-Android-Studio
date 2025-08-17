package com.example.login;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CoursesAdapter extends RecyclerView.Adapter<CoursesAdapter.CourseViewHolder> {
    private List<Course> courses;
    private Context context;

    public CoursesAdapter(List<Course> courses, Context context) {
        this.courses = courses;
        this.context = context;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courses.get(position);

        holder.tvTitulo.setText(course.getTitulo());
        holder.tvDescripcion.setText(course.getDescripcion());
        holder.tvFechaInicio.setText("Fecha inicio: " + course.getFechaInicio());
        holder.tvCosto.setText("Costo: S/. " + course.getCosto());
        holder.tvEstado.setText("Estado: " + course.getEstado());

        // Cambiar color del estado según el valor
        if ("Activo".equals(course.getEstado())) {
            holder.tvEstado.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
        } else {
            holder.tvEstado.setTextColor(context.getResources().getColor(android.R.color.holo_red_dark));
        }

        // Botón para cambiar estado
        holder.btnToggleStatus.setText("Activo".equals(course.getEstado()) ? "Deshabilitar" : "Habilitar");
        holder.btnToggleStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleCourseStatus(course, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return courses.size();
    }

    private void toggleCourseStatus(Course course, int position) {
        String newStatus = "Activo".equals(course.getEstado()) ? "Inactivo" : "Activo";

        ApiService apiService = RetrofitClient.getApiService();
        Map<String, String> statusData = new HashMap<>();
        statusData.put("id", String.valueOf(course.getId()));
        statusData.put("estado", newStatus);

        Call<CourseResponse> call = apiService.updateCourseStatus(statusData);
        call.enqueue(new Callback<CourseResponse>() {
            @Override
            public void onResponse(Call<CourseResponse> call, Response<CourseResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    CourseResponse courseResponse = response.body();
                    if (courseResponse.isSuccess()) {
                        course.setEstado(newStatus);
                        notifyItemChanged(position);
                        Toast.makeText(context, "Estado actualizado", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(context, courseResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(context, "Error al actualizar estado", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<CourseResponse> call, Throwable t) {
                Toast.makeText(context, "Error de conexión", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public class CourseViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitulo, tvDescripcion, tvFechaInicio, tvCosto, tvEstado;
        Button btnToggleStatus;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvFechaInicio = itemView.findViewById(R.id.tvFechaInicio);
            tvCosto = itemView.findViewById(R.id.tvCosto);
            tvEstado = itemView.findViewById(R.id.tvEstado);
            btnToggleStatus = itemView.findViewById(R.id.btnToggleStatus);
        }
    }
}