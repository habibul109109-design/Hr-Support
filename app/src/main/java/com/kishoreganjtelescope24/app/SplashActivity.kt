package com.kishoreganjtelescope24.app
import android.content.Intent;import android.os.Bundle;import android.os.Handler;import android.os.Looper;import androidx.appcompat.app.AppCompatActivity
class SplashActivity:AppCompatActivity(){override fun onCreate(s:Bundle?){super.onCreate(s);Handler(Looper.getMainLooper()).postDelayed({startActivity(Intent(this,MainActivity::class.java));finish()},1200)}}
