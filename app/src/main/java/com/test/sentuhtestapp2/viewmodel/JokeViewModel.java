package com.test.sentuhtestapp2.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.test.sentuhtestapp2.model.Joke;
import com.test.sentuhtestapp2.repository.JokeRepository;

import java.util.List;

public class JokeViewModel extends ViewModel {

    private JokeRepository repository =
            new JokeRepository();

    public LiveData<List<Joke>> search(String query){
        return repository.search(query);
    }

}
