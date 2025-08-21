package o;

import android.os.Looper;
/* loaded from: classes4.dex */
public abstract class yx {
    public static final xb0 a = new xb0() { // from class: o.xx
        @Override // o.xb0
        public final boolean a() {
            boolean c;
            c = yx.c();
            return c;
        }
    };

    public static boolean b() {
        return wx.a(a);
    }

    public static /* synthetic */ boolean c() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }
}
