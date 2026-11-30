package com.example.exp03;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * 实验5：RecyclerView 的 Adapter 与 ViewHolder
 * 支持两种图片来源：资源图片（imgRes）或用户从本地选择的图片（imgBitmap）
 */
public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.ViewHolder> {

    /** 列表数据实体：名称 + 图片（资源图或本地图二选一） */
    public static class Animal {
        public final String name;
        public final int imgRes;
        public final Bitmap imgBitmap;

        /** 使用资源图片（默认/预置动物图） */
        public Animal(String name, int imgRes) {
            this.name = name;
            this.imgRes = imgRes;
            this.imgBitmap = null;
        }

        /** 使用用户从本地选择的图片 */
        public Animal(String name, Bitmap imgBitmap) {
            this.name = name;
            this.imgRes = 0;
            this.imgBitmap = imgBitmap;
        }
    }

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    private final List<Animal> data;
    private OnItemClickListener listener;

    public AnimalAdapter(List<Animal> data) {
        this.data = data;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    /** 增加一条记录后列表立即更新 */
    public void addAnimal(Animal animal) {
        data.add(animal);
        notifyItemInserted(data.size() - 1);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView ivImg;
        final TextView tvName;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImg = itemView.findViewById(R.id.iv_img);
            tvName = itemView.findViewById(R.id.tv_name);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_recycler, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Animal animal = data.get(position);
        holder.tvName.setText(animal.name);
        if (animal.imgBitmap != null) {
            holder.ivImg.setImageBitmap(animal.imgBitmap);
        } else {
            holder.ivImg.setImageResource(animal.imgRes);
        }
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return data.size();
    }
}
