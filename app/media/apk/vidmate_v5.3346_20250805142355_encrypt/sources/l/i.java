package l;

import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
/* compiled from: WindowInsetsControllerCompat.java */
/* loaded from: classes.dex */
public class i extends u1.a {

    /* renamed from: u  reason: collision with root package name */
    public final Window f2235u;

    public i(Window window) {
        this.f2235u = window;
    }

    @Override // u1.a
    public final void s(int i6) {
        for (int i7 = 1; i7 <= 256; i7 <<= 1) {
            if ((i6 & i7) != 0) {
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i7 == 8) {
                            ((InputMethodManager) this.f2235u.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f2235u.getDecorView().getWindowToken(), 0);
                        }
                    } else {
                        View decorView = this.f2235u.getDecorView();
                        decorView.setSystemUiVisibility(2 | decorView.getSystemUiVisibility());
                    }
                } else {
                    View decorView2 = this.f2235u.getDecorView();
                    decorView2.setSystemUiVisibility(4 | decorView2.getSystemUiVisibility());
                }
            }
        }
    }
}
