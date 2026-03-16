package com.example.mycarservice;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ViewHolder> {

    private List<ChatActivity.ChatMessage> messageList;

    public ChatAdapter(List<ChatActivity.ChatMessage> messageList) {
        this.messageList = messageList;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_chat_message, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        ChatActivity.ChatMessage message = messageList.get(position);

        if (message.isUser()) {
            // Сообщение пользователя (справа)
            holder.layoutUser.setVisibility(View.VISIBLE);
            holder.layoutMechanic.setVisibility(View.GONE);
            holder.textUserMessage.setText(message.getMessage());
            holder.textUserTime.setText(formatTime(message.getTimestamp()));
        } else {
            // Сообщение механика (слева)
            holder.layoutUser.setVisibility(View.GONE);
            holder.layoutMechanic.setVisibility(View.VISIBLE);
            holder.textMechanicMessage.setText(message.getMessage());
            holder.textMechanicTime.setText(formatTime(message.getTimestamp()));
        }
    }

    @Override
    public int getItemCount() {
        return messageList.size();
    }

    private String formatTime(long timestamp) {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm", Locale.getDefault());
        return sdf.format(new Date(timestamp));
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public View layoutUser, layoutMechanic;
        public TextView textUserMessage, textUserTime;
        public TextView textMechanicMessage, textMechanicTime;

        public ViewHolder(View view) {
            super(view);
            layoutUser = view.findViewById(R.id.layout_user_message);
            layoutMechanic = view.findViewById(R.id.layout_mechanic_message);
            textUserMessage = view.findViewById(R.id.text_user_message);
            textUserTime = view.findViewById(R.id.text_user_time);
            textMechanicMessage = view.findViewById(R.id.text_mechanic_message);
            textMechanicTime = view.findViewById(R.id.text_mechanic_time);
        }
    }
}