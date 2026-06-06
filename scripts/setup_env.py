import os
import urllib.request
import zipfile
import subprocess
import sys

def download_file(url, dest_path):
    print(f"Downloading {url} to {dest_path}...")
    def report_progress(block_num, block_size, total_size):
        read_so_far = block_num * block_size
        if total_size > 0:
            percent = min(100, (read_so_far * 100) // total_size)
            sys.stdout.write(f"\rProgress: {percent}% ({read_so_far}/{total_size} bytes)")
            sys.stdout.flush()
        else:
            sys.stdout.write(f"\rDownloaded: {read_so_far} bytes")
            sys.stdout.flush()
            
    urllib.request.urlretrieve(url, dest_path, reporthook=report_progress)
    print("\nDownload complete.")

def main():
    root_dir = "e:/CursorProjects/TaoBaoProject"
    gradle_url = "https://services.gradle.org/distributions/gradle-8.7-bin.zip"
    temp_zip = os.path.join(root_dir, "gradle-8.7-bin.zip")
    gradle_dest = os.path.join(root_dir, "gradle-temp")
    gradle_bin_dir = os.path.join(gradle_dest, "gradle-8.7")
    
    # 1. 下载并解压 Gradle
    if not os.path.exists(os.path.join(gradle_bin_dir, "bin/gradle.bat")):
        if not os.path.exists(temp_zip):
            download_file(gradle_url, temp_zip)
            
        print("Extracting Gradle...")
        with zipfile.ZipFile(temp_zip, 'r') as zip_ref:
            zip_ref.extractall(gradle_dest)
        print("Gradle extracted successfully.")
        
        # 删除 zip 文件释放空间
        try:
            os.remove(temp_zip)
        except Exception:
            pass
    else:
        print("Gradle already installed locally.")
        
    gradle_bat = os.path.join(gradle_bin_dir, "bin/gradle.bat")
    
    # 2. 创建目录结构
    app_dir = os.path.join(root_dir, "TaobaoApp")
    server_dir = os.path.join(root_dir, "TaobaoServer")
    os.makedirs(app_dir, exist_ok=True)
    os.makedirs(server_dir, exist_ok=True)
    
    # 3. 在 TaobaoApp 中写入骨架 settings.gradle 和 build.gradle 供 wrapper 使用
    settings_content = 'rootProject.name = "TaobaoApp"\ninclude ":app"\n'
    build_content = """// Top-level build file
buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath 'com.android.tools.build:gradle:8.3.2'
    }
}

allprojects {
    repositories {
        google()
        mavenCentral()
    }
}
"""
    
    with open(os.path.join(app_dir, "settings.gradle"), "w") as f:
        f.write(settings_content)
    with open(os.path.join(app_dir, "build.gradle"), "w") as f:
        f.write(build_content)
        
    os.makedirs(os.path.join(app_dir, "app"), exist_ok=True)
    with open(os.path.join(app_dir, "app/build.gradle"), "w") as f:
        f.write("// App-level build file\napply plugin: 'com.android.application'\n")
        
    # 4. 生成 Wrapper
    print("Generating Gradle Wrapper in TaobaoApp...")
    try:
        # 强制设置 JAVA_HOME 为 Java 21 以避免 JDK 8 启动兼容性错误
        env = os.environ.copy()
        env["JAVA_HOME"] = "C:/Program Files/Java/jdk-21"
        
        # 在 TaobaoApp 目录下运行 gradle wrapper
        result = subprocess.run(
            [gradle_bat, "wrapper", "--gradle-version", "8.7"],
            cwd=app_dir,
            shell=True,
            capture_output=True,
            text=True,
            env=env
        )
        print("STDOUT:", result.stdout)
        print("STDERR:", result.stderr)
        if result.returncode == 0:
            print("Gradle wrapper generated successfully.")
        else:
            print(f"Failed to generate gradle wrapper. Return code: {result.returncode}")
    except Exception as e:
        print(f"Error executing Gradle: {e}")

if __name__ == "__main__":
    main()
