package com.taobao.mockapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.mockapp.R;
import com.taobao.mockapp.models.CartItem;
import com.taobao.mockapp.utils.ImageLoader;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private final List<CartItem> cartItems;
    private final OnCartChangeListener listener;

    public interface OnCartChangeListener {
        void onQuantityChanged(CartItem item, int newQty);
        void onSelectionChanged();
    }

    public CartAdapter(List<CartItem> cartItems, OnCartChangeListener listener) {
        this.cartItems = cartItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cart, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartItem item = cartItems.get(position);
        
        holder.tvCartName.setText(item.getName());
        holder.tvCartPrice.setText(String.format("￥%.2f", item.getPrice()));
        holder.tvCartQuantity.setText(String.valueOf(item.getQuantity()));
        holder.cbItem.setChecked(item.isSelected());
        
        // 异步加载商品图片
        ImageLoader.getInstance().displayImage(
                item.getImageUrl(), 
                holder.ivCartGoods, 
                android.R.drawable.ic_menu_report_image
        );

        // 数量减按钮
        holder.btnMinus.setOnClickListener(v -> {
            if (listener != null) {
                listener.onQuantityChanged(item, item.getQuantity() - 1);
            }
        });

        // 数量加按钮
        holder.btnPlus.setOnClickListener(v -> {
            if (listener != null) {
                listener.onQuantityChanged(item, item.getQuantity() + 1);
            }
        });

        // 勾选监听
        holder.cbItem.setOnCheckedChangeListener((buttonView, isChecked) -> {
            item.setSelected(isChecked);
            if (listener != null) {
                listener.onSelectionChanged();
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    public static class CartViewHolder extends RecyclerView.ViewHolder {
        CheckBox cbItem;
        ImageView ivCartGoods;
        TextView tvCartName;
        TextView tvCartPrice;
        TextView btnMinus;
        TextView btnPlus;
        TextView tvCartQuantity;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            cbItem = itemView.findViewById(R.id.cb_item);
            ivCartGoods = itemView.findViewById(R.id.iv_cart_goods);
            tvCartName = itemView.findViewById(R.id.tv_cart_name);
            tvCartPrice = itemView.findViewById(R.id.tv_cart_price);
            btnMinus = itemView.findViewById(R.id.btn_minus);
            btnPlus = itemView.findViewById(R.id.btn_plus);
            tvCartQuantity = itemView.findViewById(R.id.tv_cart_quantity);
        }
    }
}
