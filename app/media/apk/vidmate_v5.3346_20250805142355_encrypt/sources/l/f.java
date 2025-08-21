package l;

import android.view.View;
import android.view.Window;
/* compiled from: WindowCompat.java */
/* loaded from: classes.dex */
public final class f {
    public static void a(Window window, boolean z5) {
        int i6;
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if (z5) {
            i6 = systemUiVisibility & (-1793);
        } else {
            i6 = systemUiVisibility | 1792;
        }
        decorView.setSystemUiVisibility(i6);
    }
}
