package com.test.sentuhtestapp2.api;

import com.google.gson.annotations.SerializedName;
import com.test.sentuhtestapp2.model.Joke;

import java.util.List;

public class JokeResponse {

    @SerializedName("total")
    private int total;

    @SerializedName("result")
    private List<Joke> result;

    public int getTotal() {
        return total;
    }

    public List<Joke> getResult() {
        return result;
    }
}
