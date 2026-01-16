import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'SSVEPHomePage.dart';

void main() {
  WidgetsFlutterBinding.ensureInitialized();

  // 强制横屏
  // SystemChrome.setPreferredOrientations([
  //   DeviceOrientation.landscapeLeft,
  //   DeviceOrientation.landscapeRight
  // ]);

  // 全屏沉浸
  SystemChrome.setEnabledSystemUIMode(SystemUiMode.immersiveSticky);
  runApp(const SSVEPApp());
}

class SSVEPApp extends StatelessWidget {
  const SSVEPApp({super.key});
  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      home: SSVEPHomePage(),
    );
  }
}
