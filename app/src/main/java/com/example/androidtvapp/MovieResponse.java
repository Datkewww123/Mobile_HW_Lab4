package com.example.androidtvapp;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class MovieResponse {

    @SerializedName("results")
    private List<MovieResult> results;

    public List<MovieResult> getResults() { return results; }

    public static class MovieResult {
        @SerializedName("id")
        private long id;

        @SerializedName("title")
        private String title;

        @SerializedName("overview")
        private String overview;

        @SerializedName("poster_path")
        private String posterPath;

        public long getId() { return id; }
        public String getTitle() { return title; }
        public String getOverview() { return overview; }

        public String getFullPosterUrl() {
            if (posterPath == null) return null;
            return "https://image.tmdb.org/t/p/w500" + posterPath;
        }
    }
}