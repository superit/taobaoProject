package com.taobao.mockapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.taobao.mockapp.MainActivity;
import com.taobao.mockapp.R;
import com.taobao.mockapp.adapters.CartAdapter;
import com.taobao.mockapp.models.CartItem;
import com.taobao.mockapp.utils.DbHelper;

import java.util.ArrayList;
import java.util.List;

public class CartFragment extends Fragment implements CartAdapter.OnCartChangeListener {

    private RecyclerView rvCart;
    private CheckBox cbSelectAll;
    private TextView tvCartTotal;
    private Button btnCheckout;
    private View llEmptyCart;
    private View rlCartBottom;

    private CartAdapter cartAdapter;
    private final List<CartItem> cartItemList = new ArrayList<>();
    private DbHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cart, container, false);
        
        rvCart = view.findViewById(R.id.rv_cart);
        cbSelectAll = view.findViewById(R.id.cb_select_all);
        tvCartTotal = view.findViewById(R.id.tv_cart_total);
        btnCheckout = view.findViewById(R.id.btn_checkout);
        llEmptyCart = view.findViewById(R.id.ll_empty_cart);
        rlCartBottom = view.findViewById(R.id.rl_cart_bottom);
        
        dbHelper = new DbHelper(getContext());
        
        // 1. 初始化列表
        rvCart.setLayoutManager(new LinearLayoutManager(getContext()));
        cartAdapter = new CartAdapter(cartItemList, this);
        rvCart.setAdapter(cartAdapter);
        
        // 2. 初始化去逛逛按钮
        View btnGoShopping = view.findViewById(R.id.btn_go_shopping);
        if (btnGoShopping != null) {
            btnGoShopping.setOnClickListener(v -> {
                if (getActivity() instanceof MainActivity) {
                    BottomNavigationView bottomNav = getActivity().findViewById(R.id.bottom_navigation);
                    if (bottomNav != null) {
                        bottomNav.setSelectedItemId(R.id.navigation_taobao);
                    }
                }
            });
        }
        
        // 3. 全选按钮点击事件
        cbSelectAll.setOnClickListener(v -> {
            boolean checked = cbSelectAll.isChecked();
            for (CartItem item : cartItemList) {
                item.setSelected(checked);
            }
            cartAdapter.notifyDataSetChanged();
            calculateTotal();
        });
        
        // 4. 结算按钮点击事件 (设计6)
        btnCheckout.setOnClickListener(v -> performCheckout());
        
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        // 每次切回购物车页面时（Activity onResume），从 SQLite 加载最新数据
        refreshCart();
    }

    /**
     * 公共刷新方法，供 MainActivity 在 show/hide 切换 Tab 时主动调用。
     * 因为 show/hide 不会触发 onResume，需要手动刷新。
     */
    public void refreshCart() {
        if (dbHelper == null || cartAdapter == null) return;
        loadCartData();
    }

    private void loadCartData() {
        cartItemList.clear();
        cartItemList.addAll(dbHelper.getCartItems());
        cartAdapter.notifyDataSetChanged();
        
        if (cartItemList.isEmpty()) {
            if (llEmptyCart != null) llEmptyCart.setVisibility(View.VISIBLE);
            if (rvCart != null) rvCart.setVisibility(View.GONE);
            if (rlCartBottom != null) rlCartBottom.setVisibility(View.GONE);
        } else {
            if (llEmptyCart != null) llEmptyCart.setVisibility(View.GONE);
            if (rvCart != null) rvCart.setVisibility(View.VISIBLE);
            if (rlCartBottom != null) rlCartBottom.setVisibility(View.VISIBLE);
        }
        
        // 重置全选状态和合计价格
        checkAllSelectedState();
        calculateTotal();
    }

    /**
     * 重新算总账
     */
    private void calculateTotal() {
        double total = 0.00;
        int selectedCount = 0;
        for (CartItem item : cartItemList) {
            if (item.isSelected()) {
                total += item.getPrice() * item.getQuantity();
                selectedCount += item.getQuantity();
            }
        }
        tvCartTotal.setText(String.format("￥%.2f", total));
        btnCheckout.setText("结算(" + selectedCount + ")");
    }

    /**
     * 动态监测是否需要勾选或取消全选框
     */
    private void checkAllSelectedState() {
        boolean allSelected = !cartItemList.isEmpty();
        for (CartItem item : cartItemList) {
            if (!item.isSelected()) {
                allSelected = false;
                break;
            }
        }
        cbSelectAll.setChecked(allSelected);
    }

    private void performCheckout() {
        List<Integer> checkoutGoodsIds = new ArrayList<>();
        double totalAmount = 0.0;
        
        for (CartItem item : cartItemList) {
            if (item.isSelected()) {
                checkoutGoodsIds.add(item.getGoodsId());
                totalAmount += item.getPrice() * item.getQuantity();
            }
        }
        
        if (checkoutGoodsIds.isEmpty()) {
            Toast.makeText(getContext(), "您还没选择任何宝贝哦！", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // 弹出结算成功提示
        String message = String.format("结算成功！已为您模拟支付 ￥%.2f 元", totalAmount);
        Toast.makeText(getContext(), message, Toast.LENGTH_LONG).show();
        
        // 在 SQLite 中清除已结算商品数据 (设计6.1)
        dbHelper.clearCart(checkoutGoodsIds);
        
        // 重新刷新列表数据
        loadCartData();
    }

    // 接口回调：加减数量 (设计6.1)
    @Override
    public void onQuantityChanged(CartItem item, int newQty) {
        dbHelper.updateQuantity(item.getGoodsId(), newQty);
        loadCartData(); // 重新加载数据刷新列表
    }

    // 接口回调：单项选择状态改变
    @Override
    public void onSelectionChanged() {
        checkAllSelectedState();
        calculateTotal();
    }
}
