package com.example.flutter_demo3;

import androidx.annotation.NonNull;

import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;

public class MainActivity extends FlutterActivity {

    @Override
    public void configureFlutterEngine(@NonNull FlutterEngine flutterEngine) {
        super.configureFlutterEngine(flutterEngine);


        flutterEngine.getPlatformViewsController()
                .getRegistry()
                .registerViewFactory(
                        "ssvep_gl_view",
                        new SSVEPViewFactory()
                );
    }
}
