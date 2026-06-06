import os
from PIL import Image

def get_crop_box(img, filename):
    # 根据每张图片的特点和文字布局，设置精确的裁剪区域。
    # 设计图格式通常是：左侧为手机屏幕截图，右侧是说明文字。
    width, height = img.size
    print(f"File: {filename}, Width: {width}, Height: {height}")
    
    # 默认切出左半边包含手机屏幕的部分，去除白边
    # 通过分析，手机屏幕在左侧，一般水平居中于左侧半边
    if "设计1" in filename:
        # 欢迎界面：左侧包含手机欢迎页
        return (80, 180, 420, 780)
    elif "设计2" in filename:
        # 主界面：左侧手机屏幕
        return (70, 160, 420, 930)
    elif "设计3" in filename:
        # 注册登录：左侧手机屏幕
        return (90, 220, 395, 780)
    elif "设计4" in filename:
        # 商品列表：左侧手机屏幕
        return (95, 120, 415, 990)
    elif "设计5" in filename:
        # 商品详情：左侧商品详情截图
        return (70, 120, 410, 990)
    elif "设计6" in filename:
        # 购物车：左侧购物车截图
        return (75, 180, 410, 955)
    elif "设计7" in filename:
        # 我的淘宝：此页面最重要，因为说明写着“其余用图片代替，不需要写布局文件”
        # 我们要极其精确地切出我的淘宝手机截图
        return (65, 180, 400, 920)
    elif "设计8" in filename:
        # 获取访问权限：左侧弹窗截图
        return (75, 185, 415, 960)
    elif "设计9" in filename:
        # 查看通讯录：左侧通讯录截图
        return (75, 180, 415, 960)
    else:
        # 兜底：裁剪左半区域
        return (0, 0, width // 2, height)

def main():
    src_dir = "e:/CursorProjects/TaoBaoProject"
    dest_dir = os.path.join(src_dir, "TaobaoApp/app/src/main/res/drawable")
    os.makedirs(dest_dir, exist_ok=True)
    
    mapping = {
        "设计1.png": "welcome_bg.png",
        "设计3.png": "login_bg.png",
        "设计5.png": "goods_detail_bg.png",
        "设计7.png": "my_taobao_bg.png",
    }
    
    for filename, dest_name in mapping.items():
        src_path = os.path.join(src_dir, filename)
        if not os.path.exists(src_path):
            print(f"Skipping {filename}, source not found.")
            continue
            
        try:
            with Image.open(src_path) as img:
                box = get_crop_box(img, filename)
                cropped = img.crop(box)
                # 转换通道，确保保存为标准的 RGB/RGBA png
                if cropped.mode != 'RGB' and cropped.mode != 'RGBA':
                    cropped = cropped.convert('RGB')
                dest_path = os.path.join(dest_dir, dest_name)
                cropped.save(dest_path, "PNG")
                print(f"Cropped {filename} to {dest_path} success with box {box}.")
        except Exception as e:
            print(f"Error processing {filename}: {e}")

if __name__ == "__main__":
    main()
