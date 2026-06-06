package com.taobao.mockapp.fragments;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.taobao.mockapp.ContactActivity;
import com.taobao.mockapp.R;

public class MsgFragment extends Fragment {

    /**
     * 使用现代 ActivityResultLauncher API 发起通讯录权限申请。
     * 相比旧版 requestPermissions + onRequestPermissionsResult，
     * 此方式在 Fragment 生命周期内更可靠，不会因 Fragment 重建导致回调丢失。
     */
    private final ActivityResultLauncher<String> requestContactPermission =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), granted -> {
                if (granted) {
                    // 用户授权，跳转通讯录页面
                    goToContactActivity();
                } else {
                    // 用户拒绝，判断是否需要引导去设置页手动开启
                    boolean canAskAgain = shouldShowRequestPermissionRationale(Manifest.permission.READ_CONTACTS);
                    if (!canAskAgain) {
                        // 用户选择了「不再询问」，引导去系统设置手动开启
                        showGoToSettingsDialog();
                    }
                    // 否则静默处理，用户可再次点击按钮触发
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_msg, container, false);

        Button btnViewContacts = view.findViewById(R.id.btn_view_contacts);
        btnViewContacts.setOnClickListener(v -> checkAndGoToContacts());

        return view;
    }

    private void checkAndGoToContacts() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.READ_CONTACTS)
                == PackageManager.PERMISSION_GRANTED) {
            // 已有权限，直接跳转
            goToContactActivity();
        } else if (shouldShowRequestPermissionRationale(Manifest.permission.READ_CONTACTS)) {
            // 用户曾拒绝过但未勾选「不再询问」，先显示权限说明对话框
            showPermissionRationaleDialog();
        } else {
            // 首次申请或用户已勾选「不再询问」，直接发起系统权限弹窗
            requestContactPermission.launch(Manifest.permission.READ_CONTACTS);
        }
    }

    private void goToContactActivity() {
        Intent intent = new Intent(getActivity(), ContactActivity.class);
        startActivity(intent);
    }

    /**
     * 向用户解释为何需要通讯录权限，然后再次发起申请
     */
    private void showPermissionRationaleDialog() {
        new AlertDialog.Builder(requireContext())
                .setTitle("需要通讯录权限")
                .setMessage("读取手机通讯录需要您授予权限，这样才能帮您找到联系人。")
                .setPositiveButton("去授权", (dialog, which) ->
                        requestContactPermission.launch(Manifest.permission.READ_CONTACTS))
                .setNegativeButton("取消", null)
                .show();
    }

    /**
     * 用户已勾选「不再询问」，引导至系统设置页手动开启权限
     */
    private void showGoToSettingsDialog() {
        new AlertDialog.Builder(requireContext())
                .setTitle("权限已被禁用")
                .setMessage("您已禁止通讯录权限，请前往【设置 → 应用 → 范志博 → 权限】手动开启。")
                .setPositiveButton("去设置", (dialog, which) -> {
                    Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                    intent.setData(Uri.fromParts("package", requireActivity().getPackageName(), null));
                    startActivity(intent);
                })
                .setNegativeButton("取消", null)
                .show();
    }
}
