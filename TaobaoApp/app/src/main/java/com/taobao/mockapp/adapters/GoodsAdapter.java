package com.taobao.mockapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.mockapp.R;
import com.taobao.mockapp.models.Goods;
import com.taobao.mockapp.utils.ImageLoader;

import java.util.List;

public class GoodsAdapter extends RecyclerView.Adapter<GoodsAdapter.GoodsViewHolder> {

    private final List<Goods> goodsList;
    private final OnItemClickListener clickListener;

    public interface OnItemClickListener {
        void onItemClick(Goods goods);
        void onAddToCartClick(Goods goods);
    }

    public GoodsAdapter(List<Goods> goodsList, OnItemClickListener clickListener) {
        this.goodsList = goodsList;
        this.clickListener = clickListener;
    }

    @NonNull
    @Override
    public GoodsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_goods, parent, false);
        return new GoodsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GoodsViewHolder holder, int position) {
        Goods goods = goodsList.get(position);
        holder.tvGoodsName.setText(goods.name());
        holder.tvGoodsPrice.setText(String.format("￥%.2f", goods.price()));
        holder.tvGoodsSales.setText(goods.sales());
        holder.tvGoodsShop.setText(goods.shop());
        
        // 异步加载网络图片
        ImageLoader.getInstance().displayImage(
                goods.imageUrl(), 
                holder.ivGoodsImage, 
                android.R.drawable.ic_menu_report_image
        );

        // 卡片条目点击事件
        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onItemClick(goods);
            }
        });

        // 购物车按钮点击事件
        holder.ivAddToCart.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onAddToCartClick(goods);
            }
        });
    }

    @Override
    public int getItemCount() {
        return goodsList.size();
    }

    public static class GoodsViewHolder extends RecyclerView.ViewHolder {
        ImageView ivGoodsImage;
        TextView tvGoodsName;
        TextView tvGoodsSales;
        TextView tvGoodsShop;
        TextView tvGoodsPrice;
        ImageView ivAddToCart;

        public GoodsViewHolder(@NonNull View itemView) {
            super(itemView);
            ivGoodsImage = itemView.findViewById(R.id.iv_goods_image);
            tvGoodsName = itemView.findViewById(R.id.tv_goods_name);
            tvGoodsSales = itemView.findViewById(R.id.tv_goods_sales);
            tvGoodsShop = itemView.findViewById(R.id.tv_goods_shop);
            tvGoodsPrice = itemView.findViewById(R.id.tv_goods_price);
            ivAddToCart = itemView.findViewById(R.id.iv_add_to_cart);
        }
    }
}
