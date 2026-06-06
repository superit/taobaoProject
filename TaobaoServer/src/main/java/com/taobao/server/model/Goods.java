package com.taobao.server.model;

/**
 * 商品实体类 (Java 21 Record 声明)
 */
public record Goods(
    int id,
    String name,
    double price,
    String imageUrl,
    String sales,
    String shop
) {}
