package com.taobao.mockapp.models;

public class CartItem {
    private int id;
    private int goodsId;
    private String name;
    private double price;
    private String imageUrl;
    private int quantity;
    private boolean isSelected;

    public CartItem(int id, int goodsId, String name, double price, String imageUrl, int quantity) {
        this.id = id;
        this.goodsId = goodsId;
        this.name = name;
        this.price = price;
        this.imageUrl = imageUrl;
        this.quantity = quantity;
        this.isSelected = true; // 默认加入购物车时为选中状态
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getGoodsId() { return goodsId; }
    public void setGoodsId(int goodsId) { this.goodsId = goodsId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public boolean isSelected() { return isSelected; }
    public void setSelected(boolean selected) { isSelected = selected; }
}
