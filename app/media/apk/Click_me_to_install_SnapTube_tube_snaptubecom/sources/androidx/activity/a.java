package androidx.activity;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.activity.SystemBarStyle;
import o.cr3;
import o.q02;
import o.r02;
import o.s02;
import o.v02;
import o.vu2;
import o.w02;
/* loaded from: classes.dex */
public abstract class a {
    public static final int a = Color.argb(230, 255, 255, 255);
    public static final int b = Color.argb(128, 27, 27, 27);
    public static w02 c;

    public static final void a(ComponentActivity componentActivity, SystemBarStyle systemBarStyle, SystemBarStyle systemBarStyle2) {
        cr3.f(componentActivity, "<this>");
        cr3.f(systemBarStyle, "statusBarStyle");
        cr3.f(systemBarStyle2, "navigationBarStyle");
        View decorView = componentActivity.getWindow().getDecorView();
        cr3.e(decorView, "window.decorView");
        vu2 c2 = systemBarStyle.c();
        Resources resources = decorView.getResources();
        cr3.e(resources, "view.resources");
        boolean booleanValue = ((Boolean) c2.invoke(resources)).booleanValue();
        vu2 c3 = systemBarStyle2.c();
        Resources resources2 = decorView.getResources();
        cr3.e(resources2, "view.resources");
        boolean booleanValue2 = ((Boolean) c3.invoke(resources2)).booleanValue();
        w02 w02Var = c;
        if (w02Var == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                w02Var = new v02();
            } else if (i >= 26) {
                w02Var = new s02();
            } else if (i >= 23) {
                w02Var = new r02();
            } else {
                w02Var = new q02();
                c = w02Var;
            }
        }
        w02 w02Var2 = w02Var;
        Window window = componentActivity.getWindow();
        cr3.e(window, "window");
        w02Var2.a(systemBarStyle, systemBarStyle2, window, decorView, booleanValue, booleanValue2);
    }

    public static /* synthetic */ void b(ComponentActivity componentActivity, SystemBarStyle systemBarStyle, SystemBarStyle systemBarStyle2, int i, Object obj) {
        if ((i & 1) != 0) {
            systemBarStyle = SystemBarStyle.Companion.b(SystemBarStyle.e, 0, 0, null, 4, null);
        }
        if ((i & 2) != 0) {
            systemBarStyle2 = SystemBarStyle.Companion.b(SystemBarStyle.e, a, b, null, 4, null);
        }
        a(componentActivity, systemBarStyle, systemBarStyle2);
    }
}
