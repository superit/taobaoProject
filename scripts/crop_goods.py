import os
from PIL import Image

def main():
    src_dir = "e:/CursorProjects/TaoBaoProject"
    dest_dir = os.path.join(src_dir, "TaobaoServer/src/main/resources/static/images")
    os.makedirs(dest_dir, exist_ok=True)
    
    src_path = os.path.join(src_dir, "设计4.png")
    if not os.path.exists(src_path):
        print("Source image 设计4.png not found!")
        return
        
    try:
        with Image.open(src_path) as img:
            width, height = img.size
            print(f"设计4.png dimensions: {width}x{height}")
            
            # 定义 4 个商品图片在设计4.png中的精确像素坐标
            # 手机截图在 X=95 至 X=415 区域，商品图片是卡片左侧的正方形
            # 经过比例和位置校准，X 轴的起止大约在 110 到 220 之间
            goods_coordinates = [
                # (x1, y1, x2, y2)
                (110, 360, 220, 470),  # 商品 1: 宝宝馋了溶豆豆
                (110, 525, 220, 635),  # 商品 2: 恰恰每日坚果
                (110, 690, 220, 800),  # 商品 3: 恰恰南瓜子
                (110, 850, 220, 960)   # 商品 4: Irvins咸蛋黄鱼皮
            ]
            
            for i, coord in enumerate(goods_coordinates):
                cropped = img.crop(coord)
                if cropped.mode != 'RGB':
                    cropped = cropped.convert('RGB')
                dest_path = os.path.join(dest_dir, f"goods{i+1}.png")
                cropped.save(dest_path, "PNG")
                print(f"Cropped product {i+1} successfully to {dest_path} with coordinates {coord}")
                
    except Exception as e:
        print(f"Error cropping goods images: {e}")

if __name__ == "__main__":
    main()
