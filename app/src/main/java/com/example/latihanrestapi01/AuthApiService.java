package com.example.latihanrestapi01;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface AuthApiService {

    @Headers("Accept: application/json")
    @POST("api/login")
    Call<LoginResponse> login(@Body LoginRequest request);
}