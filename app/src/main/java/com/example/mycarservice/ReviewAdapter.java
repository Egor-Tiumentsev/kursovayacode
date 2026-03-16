package com.example.mycarservice;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ReviewAdapter extends RecyclerView.Adapter<ReviewAdapter.ViewHolder> {

    private List<Review> reviewList;

    public ReviewAdapter(List<Review> reviewList) {
        this.reviewList = reviewList;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_review, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Review review = reviewList.get(position);

        holder.textAuthor.setText(review.getAuthor());
        holder.ratingBar.setRating(review.getRating());
        holder.textReview.setText(review.getText());
        holder.textDate.setText(review.getDate());

        // Показываем фото если есть
        if (review.hasPhoto()) {
            holder.imagePhoto.setImageResource(review.getPhotoResId());
            holder.imagePhoto.setVisibility(View.VISIBLE);
        } else {
            holder.imagePhoto.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return reviewList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView textAuthor, textReview, textDate;
        public RatingBar ratingBar;
        public ImageView imagePhoto;

        public ViewHolder(View view) {
            super(view);
            textAuthor = view.findViewById(R.id.textAuthor);
            textReview = view.findViewById(R.id.textReview);
            textDate = view.findViewById(R.id.textDate);
            ratingBar = view.findViewById(R.id.ratingBarItem);
            imagePhoto = view.findViewById(R.id.imagePhoto);
        }
    }
}