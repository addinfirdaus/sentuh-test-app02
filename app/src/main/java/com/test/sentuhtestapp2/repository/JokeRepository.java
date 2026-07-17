package com.test.sentuhtestapp2.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.test.sentuhtestapp2.api.ApiClient;
import com.test.sentuhtestapp2.api.JokeResponse;
import com.test.sentuhtestapp2.model.Joke;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class JokeRepository {

    private MutableLiveData<List<Joke>> jokes =
            new MutableLiveData<>();

    public LiveData<List<Joke>> search(String query){

        ApiClient.getApi().searchJokes(query)
                .enqueue(new Callback<JokeResponse>() {
                    @Override
                    public void onResponse(Call<JokeResponse> call,
                                           Response<JokeResponse> response) {

                        if(response.isSuccessful()){
                            jokes.setValue(response.body().getResult());
                        }
                    }

                    @Override
                    public void onFailure(Call<JokeResponse> call,
                                          Throwable t) {

                        jokes.setValue(new ArrayList<>());
                    }
                });

        return jokes;
    }

}
