package com.test.sentuhtestapp2.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.test.sentuhtestapp2.R;
import com.test.sentuhtestapp2.model.Joke;

import java.util.ArrayList;
import java.util.List;

public class JokeAdapter extends RecyclerView.Adapter<JokeAdapter.ViewHolder>{

    private List<Joke> list=new ArrayList<>();

    private Context context;

    public JokeAdapter(Context context){
        this.context=context;
    }

    public void setData(List<Joke> data){

        list=data;

        notifyDataSetChanged();

    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent,
                                         int viewType) {

        View view= LayoutInflater.from(context)
                .inflate(R.layout.item_joke,parent,false);

        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,
                                 int position) {

        Joke joke=list.get(position);

        holder.txtJoke.setText(joke.getValue());

        holder.txtUrl.setText(joke.getUrl());

        if(joke.getCategories().size()>0){

            holder.txtCategory.setText(
                    joke.getCategories().get(0));

        }else{

            holder.txtCategory.setText("No Category");

        }

    }

    @Override
    public int getItemCount() {

        return list.size();

    }

    class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtJoke,txtUrl,txtCategory;

        ImageView imgIcon;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtJoke=itemView.findViewById(R.id.txtJoke);
            txtUrl=itemView.findViewById(R.id.txtUrl);
            txtCategory=itemView.findViewById(R.id.txtCategory);
            imgIcon=itemView.findViewById(R.id.imgIcon);

        }
    }

}
