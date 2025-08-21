package o;

import android.text.TextUtils;
/* loaded from: classes3.dex */
public final class cb2 {
    public static volatile boolean b;
    public static volatile boolean e;
    public static final cb2 a = new cb2();
    public static volatile String c = "";
    public static volatile String d = "";

    public final void a() {
        e = false;
        c = "";
        d = "";
    }

    public final void b(String str) {
        if (str != null) {
            c = str;
        }
        e = true;
        d = "";
    }

    public final boolean c() {
        return b;
    }

    public final boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return !cr3.a(d, str);
    }

    public final void e(boolean z) {
        b = z;
    }

    public final void f() {
        if (e) {
            d = c;
        }
    }
}
