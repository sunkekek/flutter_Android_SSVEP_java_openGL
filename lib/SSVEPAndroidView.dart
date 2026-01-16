import 'package:flutter/cupertino.dart';
import 'package:flutter/services.dart';

class SSVEPAndroidView extends StatefulWidget {
  const SSVEPAndroidView({super.key});

  @override
  State<SSVEPAndroidView> createState() => _SSVEPAndroidViewState();
}

class _SSVEPAndroidViewState extends State<SSVEPAndroidView> with WidgetsBindingObserver {
  @override
  void initState() {
    super.initState();
    WidgetsBinding.instance.addObserver(this);
  }
  @override
  void dispose() {
    WidgetsBinding.instance.removeObserver(this);
    super.dispose();
  }

  @override
  void didChangeAppLifecyckeState(AppLifecycleState state) {
    // 防止后台继续闪
    if (state == AppLifecycleState.paused || state == AppLifecycleState.inactive) {
      SystemChrome.setEnabledSystemUIMode(SystemUiMode.edgeToEdge);
    } else if (state == AppLifecycleState.resumed) {
      SystemChrome.setEnabledSystemUIMode(SystemUiMode.immersiveSticky);
    }
  }
  @override
  Widget build (BuildContext context) {
    return const AndroidView(
        viewType: 'ssvep_gl_view',
        layoutDirection:  TextDirection.ltr,
        creationParams: null,
        creationParamsCodec: StandardMessageCodec(),
    );
  }
}