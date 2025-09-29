package com.example.demons;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiService {
    @GET("characters")
    Call<List<Character>> getCharacters(@Query("name") String name);
}