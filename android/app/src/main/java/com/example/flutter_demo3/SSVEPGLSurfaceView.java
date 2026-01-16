package com.example.flutter_demo3;


import android.content.Context;
import android.opengl.GLSurfaceView;

public class SSVEPGLSurfaceView extends GLSurfaceView {

    public SSVEPGLSurfaceView(Context context) {
        super(context);

        // OpenGL ES 2.0（稳定 + 兼容性最好）
        setEGLContextClientVersion(2);

        setRenderer(new SSVEPFourTargetRenderer());

        // 持续渲染（时间驱动，不靠帧计数）
        setRenderMode(GLSurfaceView.RENDERMODE_CONTINUOUSLY);
    }
}

