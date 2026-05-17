package com.example.androidtvapp;

import android.os.Bundle;
import androidx.leanback.app.BrowseSupportFragment;
import androidx.leanback.widget.ArrayObjectAdapter;
import androidx.leanback.widget.HeaderItem;
import androidx.leanback.widget.ListRow;
import androidx.leanback.widget.ListRowPresenter;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainFragment extends BrowseSupportFragment {

    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        setTitle("My Movie App");
        loadMovies();
    }

    private void loadMovies() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://api.themoviedb.org/3/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        TmdbApi api = retrofit.create(TmdbApi.class);

        api.getPopularMovies(BuildConfig.TMDB_API_KEY)
                .enqueue(new Callback<MovieResponse>() {
                    @Override
                    public void onResponse(Call<MovieResponse> call,
                                           Response<MovieResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            displayMovies(response.body().getResults());
                        }
                    }

                    @Override
                    public void onFailure(Call<MovieResponse> call, Throwable t) {
                        t.printStackTrace();
                    }
                });
    }

    private void displayMovies(List<MovieResponse.MovieResult> results) {
        ArrayObjectAdapter rowsAdapter = new ArrayObjectAdapter(new ListRowPresenter());
        CardPresenter cardPresenter = new CardPresenter();
        ArrayObjectAdapter listRowAdapter = new ArrayObjectAdapter(cardPresenter);

        for (MovieResponse.MovieResult result : results) {
            Movie movie = new Movie();
            movie.setId(result.getId());
            movie.setTitle(result.getTitle());
            movie.setDescription(result.getOverview());
            movie.setStudio("TMDB");
            movie.setCardImageUrl(result.getFullPosterUrl());
            listRowAdapter.add(movie);
        }

        HeaderItem header = new HeaderItem(0, "Popular Movies");
        rowsAdapter.add(new ListRow(header, listRowAdapter));
        setAdapter(rowsAdapter);
    }
}