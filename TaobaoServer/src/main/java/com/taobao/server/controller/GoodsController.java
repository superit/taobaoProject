package com.taobao.server.controller;

import com.taobao.server.model.Goods;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class GoodsController {

    @GetMapping("/goods")
    public List<Goods> getGoods(HttpServletRequest request) {
        // 动态获取当前请求的协议、服务器 IP 和端口，拼接出绝对图片 URL
        String baseUrl = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort();
        
        List<Goods> goodsList = new ArrayList<>();
        goodsList.add(new Goods(
            1,
            "郑州销量过百 正品保证 宝宝馋了溶豆豆婴儿无添加...",
            32.9,
            baseUrl + "/images/goods1.png",
            "40.8万人圈粉",
            "宝宝馋了旗舰店 舟山"
        ));
        
        goodsList.add(new Goods(
            2,
            "洽洽每日坚果怡恰怡混合坚果30包干果果仁小包装...",
            79.0,
            baseUrl + "/images/goods2.png",
            "4.6万人付款",
            "洽洽食品旗舰店 合肥"
        ));
        
        goodsList.add(new Goods(
            3,
            "洽洽南瓜子恰恰纸皮南瓜籽炒货袋装小吃盐焗味...",
            24.9,
            baseUrl + "/images/goods3.png",
            "1.9万人付款",
            "洽洽官方旗舰店 合肥"
        ));
        
        goodsList.add(new Goods(
            4,
            "irvins新加坡进口网红高蛋白零食咸蛋黄鱼皮...",
            79.9,
            baseUrl + "/images/goods4.png",
            "399人付款",
            "irvins官方旗舰店"
        ));
        
        return goodsList;
    }
}
