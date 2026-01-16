# 描述
使用flutter实现SSVEP要求的刺激闪烁，通过flutter与android原生代码交互，在安卓原生端调用OpenGL ES渲染刺激，实现稳定的黑白刺激闪烁（8.0Hz、9.0Hz、10.0Hz、11.0hz）;
# 关键点
-  使用gradle代理加速下载gradle：
     distributionUrl=https\://mirrors.cloud.tencent.com/gradle/gradle-8.9-all.zip
-  使用maven代理：
        maven { url = uri("https://maven.aliyun.com/repository/google") }
        maven { url = uri("https://maven.aliyun.com/repository/releases") }
        maven { url = uri("https://maven.aliyun.com/repository/central") }
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        maven { url = uri("https://maven.aliyun.com/repository/gradle-plugin") }
        maven { url = uri("https://maven.aliyun.com/repository/apache-snapshots") }
        maven { url = uri("https://maven.aliyun.com/nexus/content/groups/public/") }
        maven { url = uri("https://jitpack.io") }
-  调用OpenGL ES渲染，实现稳定的黑白刺激闪烁
-  解决找不到io.flutter.embedding.android.FlutterActivity;问题
    对于安卓应用，单独使用Android Studio打开生成的android项目，重新配置gradle与AGP版本，解决不匹配问题