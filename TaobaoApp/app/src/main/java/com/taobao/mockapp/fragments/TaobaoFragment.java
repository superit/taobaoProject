package com.taobao.mockapp.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.taobao.mockapp.DetailActivity;
import com.taobao.mockapp.LoginActivity;
import com.taobao.mockapp.MainActivity;
import com.taobao.mockapp.R;
import com.taobao.mockapp.adapters.GoodsAdapter;
import com.taobao.mockapp.models.Goods;
import com.taobao.mockapp.utils.DbHelper;
import com.taobao.mockapp.utils.HttpUtil;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class TaobaoFragment extends Fragment implements GoodsAdapter.OnItemClickListener {

    // 10.0.2.2 为 Android 模拟器访问宿主机 Localhost 的标准 IP
    // 如果您使用真机进行测试，请将其修改为您的电脑局域网 IP (例如 192.168.x.x)
    private static final String GOODS_API_URL = "http://10.0.2.2:8080/api/goods";

    private TextView tvCity;
    private RecyclerView rvGoods;
    private GoodsAdapter goodsAdapter;
    private final List<Goods> goodsList = new ArrayList<>();
    private DbHelper dbHelper;

    /**
     * 缓存「加购被拦截」的商品，登录成功后自动加入购物车
     */
    private Goods pendingCartGoods = null;

    /**
     * 使用 ActivityResultLauncher 跳转到登录页，可以接收登录结果回调。
     * 必须在 Fragment 构造或 onCreate 阶段注册（不能在 onCreateView 之后），
     * 这里用字段方式注册以确保生命周期安全。
     */
    private final ActivityResultLauncher<Intent> loginLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            (ActivityResult result) -> {
                // 登录页以 RESULT_OK 返回，说明登录成功
                if (result.getResultCode() == AppCompatActivity.RESULT_OK && pendingCartGoods != null) {
                    // 自动将缓存的商品加入购物车
                    dbHelper.addGoods(pendingCartGoods);
                    Toast.makeText(getContext(), "登录成功，已自动加入购物车 🛒", Toast.LENGTH_SHORT).show();
                    pendingCartGoods = null;
                }
            }
    );

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_taobao, container, false);

        tvCity = view.findViewById(R.id.tv_city);
        rvGoods = view.findViewById(R.id.rv_goods);

        dbHelper = new DbHelper(getContext());

        // 1. 设置城市切换事件 (设计2.1)
        tvCity.setOnClickListener(v -> showCitySelectionDialog());

        // 2. 初始化 RecyclerView
        rvGoods.setLayoutManager(new LinearLayoutManager(getContext()));
        goodsAdapter = new GoodsAdapter(goodsList, this);
        rvGoods.setAdapter(goodsAdapter);

        // 3. 从 Tomcat 获取商品 JSON 数据 (设计4.2)
        loadGoodsData();

        return view;
    }

    private void showCitySelectionDialog() {
        final String[] cities = {"杭州", "北京", "上海", "广州", "深圳", "南京", "郑州"};
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("选择切换城市");
        builder.setItems(cities, (dialog, which) -> tvCity.setText(cities[which] + " ▼"));
        builder.show();
    }

    private void loadGoodsData() {
        HttpUtil.get(GOODS_API_URL, new HttpUtil.Callback() {
            @Override
            public void onSuccess(String response) {
                try {
                    Gson gson = new Gson();
                    Type listType = new TypeToken<List<Goods>>(){}.getType();
                    List<Goods> parsedList = gson.fromJson(response, listType);

                    if (parsedList != null) {
                        goodsList.clear();
                        goodsList.addAll(parsedList);
                        goodsAdapter.notifyDataSetChanged();
                    }
                } catch (Exception e) {
                    Toast.makeText(getContext(), "解析 JSON 数据失败: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Exception e) {
                Toast.makeText(getContext(), "无法连接 Tomcat 服务器，请检查后端服务是否启动！", Toast.LENGTH_LONG).show();
            }
        });
    }

    // 点击商品卡片进入商品详情页 (设计4.3)
    @Override
    public void onItemClick(Goods goods) {
        Intent intent = new Intent(getActivity(), DetailActivity.class);
        intent.putExtra("goods_data", goods);
        startActivity(intent);
    }

    // 点击购物车图标添加到购物车 (设计4.4)
    @Override
    public void onAddToCartClick(Goods goods) {
        SharedPreferences sp = requireContext().getSharedPreferences("user_info", Context.MODE_PRIVATE);
        String username = sp.getString("username", null);

        if (username == null || username.isEmpty()) {
            // 未登录：缓存商品，跳转登录页，等待登录结果回调后自动加购
            pendingCartGoods = goods;
            Intent intent = new Intent(getActivity(), LoginActivity.class);
            loginLauncher.launch(intent);
            return;
        }

        // 已登录：直接加购并提示用户
        dbHelper.addGoods(goods);
        Toast.makeText(getContext(), "已添加到购物车 🛒", Toast.LENGTH_SHORT).show();
    }
}
