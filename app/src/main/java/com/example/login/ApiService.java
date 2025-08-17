package com.example.login;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import java.util.Map;

public interface ApiService {
    @Headers("Content-Type: application/json")
    @POST("https://jeracorp.es/YHUAMAN/login-.php")
    Call<UserResponse> login(@Body Map<String, String> body);

    @Headers("Content-Type: application/json")
    @GET("https://jeracorp.es/YHUAMAN/getCourses.php")
    Call<CourseResponse> getCourses();

    @Headers("Content-Type: application/json")
    @POST("https://jeracorp.es/YHUAMAN/addCourse.php")
    Call<CourseResponse> addCourse(@Body Map<String, String> courseData);

    @Headers("Content-Type: application/json")
    @POST("https://jeracorp.es/YHUAMAN/updateCourseStatus.php")
    Call<CourseResponse> updateCourseStatus(@Body Map<String, String> statusData);
}