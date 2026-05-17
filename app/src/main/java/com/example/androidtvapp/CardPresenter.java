package com.example.androidtvapp;

import android.content.Context;
import android.view.ViewGroup;
import androidx.leanback.widget.ImageCardView;
import androidx.leanback.widget.Presenter;
import com.squareup.picasso.Picasso;

public class CardPresenter extends Presenter {

    private static Context mContext;
    private static final int CARD_WIDTH = 313;
    private static final int CARD_HEIGHT = 176;

    static class ViewHolder extends Presenter.ViewHolder {
        private Movie mMovie;
        private ImageCardView mCardView;

        public ViewHolder(ImageCardView view) {
            super(view);
            mCardView = view;
        }

        public void setMovie(Movie m) { mMovie = m; }
        public Movie getMovie() { return mMovie; }
        public ImageCardView getCardView() { return mCardView; }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        mContext = parent.getContext();
        ImageCardView cardView = new ImageCardView(mContext);
        cardView.setFocusable(true);
        cardView.setFocusableInTouchMode(true);
        return new ViewHolder(cardView);
    }

    @Override
    public void onBindViewHolder(Presenter.ViewHolder viewHolder, Object item) {
        Movie movie = (Movie) item;
        ViewHolder vh = (ViewHolder) viewHolder;
        vh.setMovie(movie);
        vh.mCardView.setTitleText(movie.getTitle());
        vh.mCardView.setContentText(movie.getStudio());
        vh.mCardView.setMainImageDimensions(CARD_WIDTH, CARD_HEIGHT);

        if (movie.getCardImageUrl() != null) {
            Picasso.get()
                    .load(movie.getCardImageUrl())
                    .resize(CARD_WIDTH, CARD_HEIGHT)
                    .centerCrop()
                    .into(vh.mCardView.getMainImageView());
        }
    }

    @Override
    public void onUnbindViewHolder(Presenter.ViewHolder viewHolder) {
        ViewHolder vh = (ViewHolder) viewHolder;
        vh.mCardView.setMainImage(null);
    }
}