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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.taobao.mockapp.LoginActivity;
import com.taobao.mockapp.R;

public class MyFragment extends Fragment {

    private TextView tvUsernameId;
    private SharedPreferences sp;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_my, container, false);
        tvUsernameId = view.findViewById(R.id.tv_username_id);

        sp = requireActivity().getSharedPreferences("user_info", Context.MODE_PRIVATE);

        // 将点击事件绑定到整个用户信息区容器，而不是只有用户名文字 (设计3)
        View rlUserInfo = view.findViewById(R.id.rl_user_info);
        rlUserInfo.setOnClickListener(v -> {
            String currentUsername = sp.getString("username", null);
            if (currentUsername == null) {
                Intent intent = new Intent(getActivity(), LoginActivity.class);
                startActivity(intent);
            } else {
                showLogoutDialog(currentUsername);
            }
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        // 每次重新可见时刷新登录态用户名展示 (设计3.3)
        refreshLoginState();
    }

    /**
     * 公共刷新方法，供 MainActivity 在 show/hide 切换 Tab 时主动调用
     */
    public void refreshLoginState() {
        if (sp == null || tvUsernameId == null) return;
        String username = sp.getString("username", null);
        if (username != null && !username.isEmpty()) {
            tvUsernameId.setText(username);
        } else {
            tvUsernameId.setText("点击登录");
        }
    }

    private void showLogoutDialog(String username) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("账户管理");
        builder.setMessage("当前登录账户: " + username + "\n确定要退出登录吗？");
        builder.setPositiveButton("退出登录", (dialog, which) -> {
            SharedPreferences.Editor editor = sp.edit();
            editor.remove("username");
            editor.remove("password");
            editor.apply();
            refreshLoginState();
            Toast.makeText(getContext(), "已安全退出登录", Toast.LENGTH_SHORT).show();
        });
        builder.setNegativeButton("取消", null);
        builder.show();
    }
}
