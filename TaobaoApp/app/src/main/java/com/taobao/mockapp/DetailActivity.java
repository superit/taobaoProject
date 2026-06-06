package com.taobao.mockapp;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.taobao.mockapp.models.Goods;
import com.taobao.mockapp.utils.DbHelper;
import com.taobao.mockapp.utils.ImageLoader;

public class DetailActivity extends AppCompatActivity {

    private Goods goods;
    private DbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        dbHelper = new DbHelper(this);

        // 1. 获取传入的商品数据
        goods = (Goods) getIntent().getSerializableExtra("goods_data");

        ImageButton btnBack = findViewById(R.id.btn_back);
        Button btnAddToCart = findViewById(R.id.btn_add_to_cart_detail);
        Button btnBuyNow = findViewById(R.id.btn_buy_now);

        ImageView ivDetailImage = findViewById(R.id.iv_detail_image);
        TextView tvDetailPrice = findViewById(R.id.tv_detail_price);
        TextView tvDetailCouponPrice = findViewById(R.id.tv_detail_coupon_price);
        TextView tvDetailSales = findViewById(R.id.tv_detail_sales);
        TextView tvDetailName = findViewById(R.id.tv_detail_name);
        TextView tvDetailShop = findViewById(R.id.tv_detail_shop);

        // 绑定商品数据到 UI
        if (goods != null) {
            tvDetailName.setText(goods.name());
            tvDetailPrice.setText(String.format("￥%.2f", goods.price()));
            // 券后价，减去 3 元作为展示
            tvDetailCouponPrice.setText(String.format("暖冬券后 ¥%.2f", Math.max(0, goods.price() - 3)));
            tvDetailSales.setText(goods.sales());
            tvDetailShop.setText(goods.shop());

            // 异步加载商品网络图片
            ImageLoader.getInstance().displayImage(
                    goods.imageUrl(),
                    ivDetailImage,
                    android.R.drawable.ic_menu_report_image
            );
        }

        // 2. 返回上一页
        btnBack.setOnClickListener(v -> finish());

        // 3. 添加到购物车逻辑 (设计5.2)
        btnAddToCart.setOnClickListener(v -> {
            SharedPreferences sp = getSharedPreferences("user_info", Context.MODE_PRIVATE);
            String username = sp.getString("username", null);
            if (username == null || username.isEmpty()) {
                Toast.makeText(DetailActivity.this, "请先登录账号！", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(DetailActivity.this, LoginActivity.class);
                startActivity(intent);
                return;
            }

            if (goods != null) {
                dbHelper.addGoods(goods);
                Toast.makeText(DetailActivity.this, "成功加入本地购物车 🛒", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(DetailActivity.this, "商品数据加载失败！", Toast.LENGTH_SHORT).show();
            }
        });

        // 立即购买模拟
        btnBuyNow.setOnClickListener(v -> {
            SharedPreferences sp = getSharedPreferences("user_info", Context.MODE_PRIVATE);
            String username = sp.getString("username", null);
            if (username == null || username.isEmpty()) {
                Toast.makeText(DetailActivity.this, "请先登录账号！", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(DetailActivity.this, LoginActivity.class);
                startActivity(intent);
                return;
            }

            if (goods != null) {
                Toast.makeText(DetailActivity.this, "购买成功！应付金额: ￥" + goods.price(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
