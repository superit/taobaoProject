package com.taobao.mockapp.models;

/**
 * 通讯录联系人模型类 (Java 21 Record 声明)
 */
public record ContactInfo(
    String name,
    String phone
) {}
