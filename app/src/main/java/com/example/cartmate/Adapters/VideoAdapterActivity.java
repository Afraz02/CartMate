package com.example.cartmate.Adapters;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cartmate.R;

import java.util.ArrayList;

public class VideoAdapterActivity extends RecyclerView.Adapter<VideoAdapterActivity.VideoViewHolder> {

    private final ArrayList<Uri> videoUris;
    private final Context context;

    public VideoAdapterActivity(ArrayList<Uri> videoUris, Context context) {
        this.videoUris = videoUris;
        this.context = context;
    }

    @NonNull
    @Override
    public VideoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.activity_video_adapter, parent, false);
        return new VideoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VideoViewHolder holder, int position) {
        Uri videoUri = videoUris.get(position);
        holder.videoView.setVideoURI(videoUri);
        MediaController mediaController = new MediaController(context);
        mediaController.setAnchorView(holder.videoView);
        holder.videoView.setMediaController(mediaController);
        holder.videoView.seekTo(1);
    }

    @Override
    public int getItemCount() {
        return videoUris.size();
    }

    static class VideoViewHolder extends RecyclerView.ViewHolder {
        VideoView videoView;

        public VideoViewHolder(@NonNull View itemView) {
            super(itemView);
            videoView = itemView.findViewById(R.id.videoItemView);
        }
    }
}
