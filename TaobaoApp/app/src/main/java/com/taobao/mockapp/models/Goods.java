package com.taobao.mockapp.models;

import java.io.Serializable;

/**
 * 客户端商品模型类 (Java 21 Record 声明)
 */
public record Goods(
    int id,
    String name,
    double price,
    String imageUrl,
    String sales,
    String shop
) implements Serializable {}
