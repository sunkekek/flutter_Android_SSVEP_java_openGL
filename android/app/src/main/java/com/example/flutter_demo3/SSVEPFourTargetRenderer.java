package com.example.flutter_demo3;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class SSVEPFourTargetRenderer implements GLSurfaceView.Renderer {

    // 四个SSVEP目标频率
    private  static final float[] FREQUENCIES = {
            8.0f,   // 左上
            9.0f,   // 右上
            10.0f,  // 左下
            11.0f   // 右下
    };
    private  long startTimeNs;
    private int width;
    private int height;

    //onSurfaceCreated
    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig config) {
        startTimeNs = System.nanoTime();

        // 禁用抖动，减少颜色误差
        GLES20.glDisable(GLES20.GL_DITHER);
    }
    @Override
    public void onSurfaceChanged(GL10 gl, int w, int h) {
        width = w;
        height = h;
        GLES20.glViewport(0, 0, w, h);
    }

    @Override
    public void onDrawFrame(GL10 gl) {
        long now = System.nanoTime();
        double t = (now - startTimeNs) / 1e9; // 秒

        int halfW = width / 2;
        int halfH = height / 2;

        // 左上：8 Hz
        drawBlock(0, halfH, halfW, height, FREQUENCIES[0], t);

        // 右上：9 Hz
        drawBlock(halfW, halfH, width, height, FREQUENCIES[1], t);

        // 左下：10 Hz
        drawBlock(0, 0, halfW, halfH, FREQUENCIES[2], t);

        // 右下：11 Hz
        drawBlock(halfW, 0, width, halfH, FREQUENCIES[3], t);
    }

    private void drawBlock(
            int x0, int y0,
            int x1, int y1,
            float frequency,
            double t
    ) {
        // 时间连续相位（关键）
        double phase = Math.sin(2.0 * Math.PI * frequency * t);

        if (phase >= 0) {
            GLES20.glClearColor(1f, 1f, 1f, 1f); // 白
        } else {
            GLES20.glClearColor(0f, 0f, 0f, 1f); // 黑
        }

        GLES20.glEnable(GLES20.GL_SCISSOR_TEST);
        GLES20.glScissor(x0, y0, x1 - x0, y1 - y0);
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        GLES20.glDisable(GLES20.GL_SCISSOR_TEST);
    }
}
