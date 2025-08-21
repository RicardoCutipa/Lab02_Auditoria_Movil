package o;

import android.util.Log;
/* loaded from: classes2.dex */
public class jb4 {
    public static final jb4 c = new jb4("FirebaseCrashlytics");
    public final String a;
    public int b = 4;

    public jb4(String str) {
        this.a = str;
    }

    public static jb4 f() {
        return c;
    }

    public final boolean a(int i) {
        if (this.b > i && !Log.isLoggable(this.a, i)) {
            return false;
        }
        return true;
    }

    public void b(String str) {
        c(str, null);
    }

    public void c(String str, Throwable th) {
        if (a(3)) {
            Log.d(this.a, str, th);
        }
    }

    public void d(String str) {
        e(str, null);
    }

    public void e(String str, Throwable th) {
        if (a(6)) {
            Log.e(this.a, str, th);
        }
    }

    public void g(String str) {
        h(str, null);
    }

    public void h(String str, Throwable th) {
        if (a(4)) {
            Log.i(this.a, str, th);
        }
    }

    public void i(String str) {
        j(str, null);
    }

    public void j(String str, Throwable th) {
        if (a(2)) {
            Log.v(this.a, str, th);
        }
    }

    public void k(String str) {
        l(str, null);
    }

    public void l(String str, Throwable th) {
        if (a(5)) {
            Log.w(this.a, str, th);
        }
    }
}
