package com.example.androidtvapp;

import android.os.Bundle;
import androidx.leanback.app.DetailsSupportFragment;
import androidx.leanback.widget.ArrayObjectAdapter;
import androidx.leanback.widget.ClassPresenterSelector;
import androidx.leanback.widget.DetailsOverviewRow;
import androidx.leanback.widget.FullWidthDetailsOverviewRowPresenter;
import androidx.leanback.widget.ListRow;
import androidx.leanback.widget.ListRowPresenter;

public class VideoDetailsFragment extends DetailsSupportFragment {

    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        Movie movie = (Movie) getActivity()
                .getIntent()
                .getSerializableExtra(DetailsActivity.MOVIE);

        if (movie == null) return;

        ClassPresenterSelector selector = new ClassPresenterSelector();
        FullWidthDetailsOverviewRowPresenter detailsPresenter =
                new FullWidthDetailsOverviewRowPresenter(new DetailsDescriptionPresenter());
        selector.addClassPresenter(DetailsOverviewRow.class, detailsPresenter);
        selector.addClassPresenter(ListRow.class, new ListRowPresenter());

        ArrayObjectAdapter adapter = new ArrayObjectAdapter(selector);

        DetailsOverviewRow detailsRow = new DetailsOverviewRow(movie);
        adapter.add(detailsRow);

        setAdapter(adapter);
    }
}