package com.taobao.mockapp.utils;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.taobao.mockapp.models.CartItem;
import com.taobao.mockapp.models.Goods;

import java.util.ArrayList;
import java.util.List;

public class DbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "taobao_cart.db";
    private static final int DATABASE_VERSION = 1;
    
    private static final String TABLE_CART = "cart";
    private static final String KEY_ID = "id";
    private static final String KEY_GOODS_ID = "goods_id";
    private static final String KEY_NAME = "name";
    private static final String KEY_PRICE = "price";
    private static final String KEY_IMAGE_URL = "image_url";
    private static final String KEY_QUANTITY = "quantity";

    public DbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_CART_TABLE = "CREATE TABLE " + TABLE_CART + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_GOODS_ID + " INTEGER UNIQUE,"
                + KEY_NAME + " TEXT NOT NULL,"
                + KEY_PRICE + " REAL NOT NULL,"
                + KEY_IMAGE_URL + " TEXT,"
                + KEY_QUANTITY + " INTEGER DEFAULT 1" + ")";
        db.execSQL(CREATE_CART_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CART);
        onCreate(db);
    }

    /**
     * 添加商品到购物车
     */
    public synchronized void addGoods(Goods goods) {
        SQLiteDatabase db = this.getWritableDatabase();
        
        // 检查是否已存在此商品
        Cursor cursor = db.query(TABLE_CART, new String[]{KEY_QUANTITY}, 
                KEY_GOODS_ID + "=?", new String[]{String.valueOf(goods.id())}, 
                null, null, null);
        
        if (cursor != null && cursor.moveToFirst()) {
            // 已存在，数量自增
            int currentQty = cursor.getInt(0);
            ContentValues values = new ContentValues();
            values.put(KEY_QUANTITY, currentQty + 1);
            db.update(TABLE_CART, values, KEY_GOODS_ID + "=?", new String[]{String.valueOf(goods.id())});
            cursor.close();
        } else {
            // 不存在，新加入
            ContentValues values = new ContentValues();
            values.put(KEY_GOODS_ID, goods.id());
            values.put(KEY_NAME, goods.name());
            values.put(KEY_PRICE, goods.price());
            values.put(KEY_IMAGE_URL, goods.imageUrl());
            values.put(KEY_QUANTITY, 1);
            db.insert(TABLE_CART, null, values);
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /**
     * 查询所有购物车商品
     */
    public synchronized List<CartItem> getCartItems() {
        List<CartItem> cartItems = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_CART;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            int idIndex = cursor.getColumnIndex(KEY_ID);
            int goodsIdIndex = cursor.getColumnIndex(KEY_GOODS_ID);
            int nameIndex = cursor.getColumnIndex(KEY_NAME);
            int priceIndex = cursor.getColumnIndex(KEY_PRICE);
            int imgIndex = cursor.getColumnIndex(KEY_IMAGE_URL);
            int qtyIndex = cursor.getColumnIndex(KEY_QUANTITY);
            
            do {
                CartItem item = new CartItem(
                        cursor.getInt(idIndex),
                        cursor.getInt(goodsIdIndex),
                        cursor.getString(nameIndex),
                        cursor.getDouble(priceIndex),
                        cursor.getString(imgIndex),
                        cursor.getInt(qtyIndex)
                );
                cartItems.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return cartItems;
    }

    /**
     * 更新商品数量
     */
    public synchronized void updateQuantity(int goodsId, int newQuantity) {
        SQLiteDatabase db = this.getWritableDatabase();
        if (newQuantity <= 0) {
            deleteGoods(goodsId);
        } else {
            ContentValues values = new ContentValues();
            values.put(KEY_QUANTITY, newQuantity);
            db.update(TABLE_CART, values, KEY_GOODS_ID + "=?", new String[]{String.valueOf(goodsId)});
        }
    }

    /**
     * 从购物车中删除某商品
     */
    public synchronized void deleteGoods(int goodsId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_CART, KEY_GOODS_ID + "=?", new String[]{String.valueOf(goodsId)});
    }

    /**
     * 批量结算清除数据
     */
    public synchronized void clearCart(List<Integer> goodsIds) {
        if (goodsIds == null || goodsIds.isEmpty()) return;
        SQLiteDatabase db = this.getWritableDatabase();
        db.beginTransaction();
        try {
            for (Integer goodsId : goodsIds) {
                db.delete(TABLE_CART, KEY_GOODS_ID + "=?", new String[]{String.valueOf(goodsId)});
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }
}
