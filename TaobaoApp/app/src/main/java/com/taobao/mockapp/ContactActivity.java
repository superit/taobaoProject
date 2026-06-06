package com.taobao.mockapp;

import android.Manifest;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.taobao.mockapp.adapters.ContactAdapter;
import com.taobao.mockapp.models.ContactInfo;

import java.util.ArrayList;
import java.util.List;

public class ContactActivity extends AppCompatActivity implements ContactAdapter.OnContactClickListener {

    private RecyclerView rvContacts;
    private EditText etSearch;
    private ContactAdapter adapter;
    private final List<ContactInfo> fullContactList = new ArrayList<>();
    private final List<ContactInfo> filteredContactList = new ArrayList<>();
    private android.view.View llEmptyContacts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        ImageButton btnBack = findViewById(R.id.btn_contact_back);
        etSearch = findViewById(R.id.et_contact_search);
        rvContacts = findViewById(R.id.rv_contacts);
        llEmptyContacts = findViewById(R.id.ll_empty_contacts);

        btnBack.setOnClickListener(v -> finish());

        rvContacts.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ContactAdapter(filteredContactList, this);
        rvContacts.setAdapter(adapter);

        // 1. 读取通讯录数据 (设计9.1)
        loadContacts();

        // 2. 联系人模糊搜索过滤
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterContacts(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void loadContacts() {
        fullContactList.clear();

        // 读取真实手机通讯录 (需已持有 READ_CONTACTS 权限)
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS) == PackageManager.PERMISSION_GRANTED) {
            ContentResolver resolver = getContentResolver();
            Cursor cursor = resolver.query(
                    ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                    new String[]{ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME, ContactsContract.CommonDataKinds.Phone.NUMBER},
                    null, null, ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME + " ASC"
            );

            if (cursor != null) {
                int nameIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME);
                int phoneIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER);
                while (cursor.moveToNext()) {
                    if (nameIndex != -1 && phoneIndex != -1) {
                        String name = cursor.getString(nameIndex);
                        String phone = cursor.getString(phoneIndex);
                        if (name != null && phone != null) {
                            fullContactList.add(new ContactInfo(name, phone));
                        }
                    }
                }
                cursor.close();
            }

            if (fullContactList.isEmpty()) {
                Toast.makeText(this, "手机通讯录中暂无联系人", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "未获得通讯录权限，无法读取联系人", Toast.LENGTH_SHORT).show();
        }

        filteredContactList.clear();
        filteredContactList.addAll(fullContactList);
        adapter.notifyDataSetChanged();
        updateEmptyView();
    }

    private void filterContacts(String query) {
        filteredContactList.clear();
        if (query == null || query.trim().isEmpty()) {
            filteredContactList.addAll(fullContactList);
        } else {
            String lowerQuery = query.toLowerCase().trim();
            for (ContactInfo contact : fullContactList) {
                if (contact.name().toLowerCase().contains(lowerQuery) || contact.phone().contains(lowerQuery)) {
                    filteredContactList.add(contact);
                }
            }
        }
        adapter.notifyDataSetChanged();
        updateEmptyView();
    }

    private void updateEmptyView() {
        if (llEmptyContacts != null) {
            if (filteredContactList.isEmpty()) {
                llEmptyContacts.setVisibility(android.view.View.VISIBLE);
                rvContacts.setVisibility(android.view.View.GONE);
            } else {
                llEmptyContacts.setVisibility(android.view.View.GONE);
                rvContacts.setVisibility(android.view.View.VISIBLE);
            }
        }
    }

    // 点击添加按钮，返回联系人信息 (设计9.1)
    @Override
    public void onAddClick(ContactInfo contact) {
        Toast.makeText(this, "成功添加联系人: " + contact.name() + " (" + contact.phone() + ")", Toast.LENGTH_LONG).show();
        
        Intent resultIntent = new Intent();
        resultIntent.putExtra("contact_name", contact.name());
        resultIntent.putExtra("contact_phone", contact.phone());
        setResult(RESULT_OK, resultIntent);
        
        finish(); // 关闭页面返回
    }
}
