package com.test.sentuhtestapp2.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiService {

    @GET("jokes/search")
    Call<JokeResponse> searchJokes(
            @Query("query") String query
    );
}
