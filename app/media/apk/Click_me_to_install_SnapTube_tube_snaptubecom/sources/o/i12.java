package o;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
/* loaded from: classes2.dex */
public class i12 extends com.google.android.material.tabs.a {
    public static float e(float f) {
        return (float) (1.0d - Math.cos((f * 3.141592653589793d) / 2.0d));
    }

    public static float f(float f) {
        return (float) Math.sin((f * 3.141592653589793d) / 2.0d);
    }

    @Override // com.google.android.material.tabs.a
    public void c(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        float f2;
        float e;
        RectF a = com.google.android.material.tabs.a.a(tabLayout, view);
        RectF a2 = com.google.android.material.tabs.a.a(tabLayout, view2);
        if (a.left < a2.left) {
            f2 = e(f);
            e = f(f);
        } else {
            f2 = f(f);
            e = e(f);
        }
        drawable.setBounds(nj.c((int) a.left, (int) a2.left, f2), drawable.getBounds().top, nj.c((int) a.right, (int) a2.right, e), drawable.getBounds().bottom);
    }
}
