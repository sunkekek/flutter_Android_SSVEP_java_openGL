package com.example.flutter_demo3;

import android.content.Context;
import android.view.View;

import androidx.annotation.Nullable;

import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;

public class SSVEPViewFactory extends PlatformViewFactory {
    public SSVEPViewFactory() {
        super(StandardMessageCodec.INSTANCE);
    }
    @Override
    public PlatformView create(Context context, int viewId, Object args) {
        return new PlatformView() {
            private final SSVEPGLSurfaceView glView = new SSVEPGLSurfaceView(context);
            @Nullable
            @Override
            public View getView() {
                return glView;
            }

            @Override
            public void dispose() {

            }
        };
    }
}
