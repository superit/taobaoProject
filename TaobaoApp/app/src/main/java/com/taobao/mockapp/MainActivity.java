package com.taobao.mockapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.taobao.mockapp.fragments.CartFragment;
import com.taobao.mockapp.fragments.MsgFragment;
import com.taobao.mockapp.fragments.MyFragment;
import com.taobao.mockapp.fragments.TaobaoFragment;
import com.taobao.mockapp.fragments.WeitaoFragment;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private final Map<Integer, Fragment> fragmentMap = new HashMap<>();
    private Fragment activeFragment;
    private FragmentManager fragmentManager;
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fragmentManager = getSupportFragmentManager();

        // 预载 Fragments (设计2.5)
        fragmentMap.put(R.id.navigation_taobao, new TaobaoFragment());
        fragmentMap.put(R.id.navigation_weitao, new WeitaoFragment());
        fragmentMap.put(R.id.navigation_msg, new MsgFragment());
        fragmentMap.put(R.id.navigation_cart, new CartFragment());
        fragmentMap.put(R.id.navigation_my, new MyFragment());

        bottomNavigation = findViewById(R.id.bottom_navigation);

        // 默认显示首页 Tab
        switchFragment(R.id.navigation_taobao);

        // 设置 Tab 选择切换事件
        bottomNavigation.setOnItemSelectedListener(item -> {
            switchFragment(item.getItemId());
            return true;
        });
    }

    /**
     * 从外部（如TaobaoFragment）调用，直接切换到购物车Tab并刷新数据
     */
    public void navigateToCart() {
        bottomNavigation.setSelectedItemId(R.id.navigation_cart);
    }

    private void switchFragment(int tabId) {
        Fragment target = fragmentMap.get(tabId);
        if (target == null) return;

        FragmentTransaction transaction = fragmentManager.beginTransaction();

        if (activeFragment == null) {
            // 首次显示
            transaction.add(R.id.fragment_container, target).commit();
            activeFragment = target;
        } else if (activeFragment != target) {
            // 如果已添加，则展示；否则添加并展示；同时隐藏当前的
            if (!target.isAdded()) {
                transaction.hide(activeFragment).add(R.id.fragment_container, target).commit();
            } else {
                transaction.hide(activeFragment).show(target).commit();
            }
            activeFragment = target;
        }

        // show/hide 不触发 onResume，切换到对应 Tab 时主动刷新数据
        if (tabId == R.id.navigation_cart && target instanceof CartFragment) {
            ((CartFragment) target).refreshCart();
        } else if (tabId == R.id.navigation_my && target instanceof MyFragment) {
            ((MyFragment) target).refreshLoginState();
        }
    }
}
