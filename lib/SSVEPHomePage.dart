import 'dart:io';
import 'package:flutter/material.dart';
import 'SSVEPAndroidView.dart';

class SSVEPHomePage extends StatelessWidget {
  const SSVEPHomePage({super.key});
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Colors.black,
      body: SafeArea(
        child: Platform.isAndroid ?
        const SSVEPAndroidView() :
        const Text('SSVEP only supported on Android', style: TextStyle(color: Colors.white),),
      ),
    );
  }
}