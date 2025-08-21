package com.nemo.vidmate.host;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.TextView;
import b3.b;
import com.nemo.vidmate.MyApplication;
import com.nemo.vidmate.update.a;
import com.video.fun.app.R;
import java.lang.ref.SoftReference;
import l.f;
import l.g;
import l.i;
import l.j;
import l.k;
import l.l;
import u1.a;
import y2.e;
/* loaded from: classes.dex */
public class WelcomeActivity extends Activity {

    /* renamed from: a  reason: collision with root package name */
    public e f1049a;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        a iVar;
        super.onCreate(bundle);
        MainActivity.a(this);
        setContentView(R.layout.host_welcome);
        Window window = getWindow();
        Window window2 = getWindow();
        getWindow().getDecorView();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            iVar = new l(window2);
        } else if (i6 >= 26) {
            iVar = new k(window2);
        } else if (i6 >= 23) {
            iVar = new j(window2);
        } else {
            iVar = new i(window2);
        }
        iVar.s(1);
        iVar.s(2);
        Window window3 = getWindow();
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 30) {
            g.a(window3, false);
        } else {
            f.a(window3, false);
        }
        if (i7 >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        window.getDecorView().setSystemUiVisibility(5122);
        window.setFlags(1024, 1024);
        if (MyApplication.f1035k) {
            e eVar = new e((ProgressBar) findViewById(R.id.progressBar), new Handler(Looper.getMainLooper()));
            this.f1049a = eVar;
            eVar.f4779b = new SoftReference<>((TextView) findViewById(R.id.textView));
        }
        com.nemo.vidmate.update.a aVar = a.C0015a.f1061a;
        if (aVar != null) {
            aVar.c(this, "com.nemo.vidmate.WelcomeActivity", new b(this));
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        Handler handler;
        e eVar = this.f1049a;
        if (eVar != null && (handler = eVar.f4780c) != null) {
            System.out.println("ProgressBarController.cancelProgress");
            handler.removeCallbacks(eVar.e);
            handler.post(eVar.f4782f);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        e eVar = this.f1049a;
        if (eVar != null) {
            MyApplication.f1031g.getSharedPreferences("shadow", 0).edit().putInt("loadProgress", eVar.f4781d).commit();
        }
        finish();
        overridePendingTransition(0, 0);
    }
}
