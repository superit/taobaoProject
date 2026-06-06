package com.taobao.mockapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.mockapp.R;
import com.taobao.mockapp.models.ContactInfo;

import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {

    private final List<ContactInfo> contactList;
    private final OnContactClickListener clickListener;

    public interface OnContactClickListener {
        void onAddClick(ContactInfo contact);
    }

    public ContactAdapter(List<ContactInfo> contactList, OnContactClickListener clickListener) {
        this.contactList = contactList;
        this.clickListener = clickListener;
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_contact, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        ContactInfo contact = contactList.get(position);
        holder.tvContactName.setText(contact.name());
        holder.tvContactPhone.setText(contact.phone());
        
        // 使用系统内置图标或圆角背景
        holder.ivAvatar.setImageResource(android.R.drawable.sym_def_app_icon);

        // “添加”按钮点击事件
        holder.btnAdd.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onAddClick(contact);
            }
        });
    }

    @Override
    public int getItemCount() {
        return contactList.size();
    }

    public static class ContactViewHolder extends RecyclerView.ViewHolder {
        ImageView ivAvatar;
        TextView tvContactName;
        TextView tvContactPhone;
        Button btnAdd;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            ivAvatar = itemView.findViewById(R.id.iv_contact_avatar);
            tvContactName = itemView.findViewById(R.id.tv_contact_name);
            tvContactPhone = itemView.findViewById(R.id.tv_contact_phone);
            btnAdd = itemView.findViewById(R.id.btn_add_contact);
        }
    }
}
