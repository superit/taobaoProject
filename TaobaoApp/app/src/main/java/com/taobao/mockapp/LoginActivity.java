package com.taobao.mockapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;
    private EditText etSmsCode;
    private Button btnGetCode;
    private Button btnLogin;
    private Button btnAlipayLogin;
    
    private String sentCode = ""; // 记录发送的模拟验证码
    private CountDownTimer countDownTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        etSmsCode = findViewById(R.id.et_sms_code);
        btnGetCode = findViewById(R.id.btn_get_code);
        btnLogin = findViewById(R.id.btn_login);
        btnAlipayLogin = findViewById(R.id.btn_alipay_login);

        ImageButton btnLoginBack = findViewById(R.id.btn_login_back);
        btnLoginBack.setOnClickListener(v -> finish());

        // 1. 获取验证码按钮事件 (设计3.4)
        btnGetCode.setOnClickListener(v -> sendSmsCode());

        // 2. 登录按钮事件 (设计3.2)
        btnLogin.setOnClickListener(v -> performLogin());

        // 3. 支付宝快捷登录 (设计3.1)
        btnAlipayLogin.setOnClickListener(v -> performAlipayLogin());

        TextView tvEyeToggle = findViewById(R.id.tv_eye_toggle);
        tvEyeToggle.setOnClickListener(v -> {
            int inputType = etPassword.getInputType();
            if (inputType == (android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD)) {
                // 当前是密文，切换为明文
                etPassword.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                tvEyeToggle.setText("🙈"); // 用可爱的猴子闭眼代替
            } else {
                // 当前是明文，切换为密文
                etPassword.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
                tvEyeToggle.setText("👁");
            }
            // 保持光标在最右侧
            etPassword.setSelection(etPassword.getText().length());
        });

        TextView tvRegister = findViewById(R.id.tv_register_link);
        tvRegister.setOnClickListener(v -> {
            etUsername.setText("淘宝新用户");
            etPassword.setText("123456");
            Toast.makeText(LoginActivity.this, "已为您快捷生成临时账号密码，请点击登录！", Toast.LENGTH_SHORT).show();
        });
    }

    private void sendSmsCode() {
        // 随机生成 4 位数验证码
        Random random = new Random();
        sentCode = String.format("%04d", random.nextInt(10000));
        
        Toast.makeText(this, "【手机淘宝】您的验证码是：" + sentCode + "，请勿泄露！", Toast.LENGTH_LONG).show();

        // 启动 60 秒倒计时
        btnGetCode.setEnabled(false);
        countDownTimer = new CountDownTimer(60000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                btnGetCode.setText((millisUntilFinished / 1000) + "s");
            }

            @Override
            public void onFinish() {
                btnGetCode.setEnabled(true);
                btnGetCode.setText("获取验证码");
            }
        }.start();
    }

    private void performLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String smsCode = etSmsCode.getText().toString().trim();

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, "用户名或密码不能为空！", Toast.LENGTH_SHORT).show();
            return;
        }

        // 验证验证码：如果发送过，则校验；如果没有发送，则模拟提示
        if (!TextUtils.isEmpty(sentCode) && !smsCode.equals(sentCode)) {
            Toast.makeText(this, "验证码输入错误！", Toast.LENGTH_SHORT).show();
            return;
        }

        // 保存到 shared_preferences (设计3.2)
        SharedPreferences sp = getSharedPreferences("user_info", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("username", username);
        editor.putString("password", password);
        editor.apply();

        Toast.makeText(this, "登录成功！", Toast.LENGTH_SHORT).show();
        setResult(RESULT_OK); // 通知调用方登录成功
        finish(); // 登录成功后销毁自身
    }

    private void performAlipayLogin() {
        // 模拟生成支付宝免密快捷登录
        String username = "支付宝会员_88";
        SharedPreferences sp = getSharedPreferences("user_info", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("username", username);
        editor.putString("password", "alipay_session_token");
        editor.apply();

        Toast.makeText(this, "支付宝快捷登录成功！", Toast.LENGTH_SHORT).show();
        setResult(RESULT_OK); // 通知调用方登录成功
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}
