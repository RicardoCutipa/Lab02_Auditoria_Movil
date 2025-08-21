package a1;

import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseIntArray;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class n {
    public /* synthetic */ n(x0.f fVar) {
        new SparseIntArray();
        g(fVar);
    }

    public static void a(String str, boolean z5) {
        if (z5) {
            return;
        }
        throw new IllegalArgumentException(str);
    }

    public static void b(boolean z5) {
        if (z5) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void c(String str) {
        boolean z5;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            return;
        }
        throw new IllegalStateException(str);
    }

    public static void d(String str) {
        if (!TextUtils.isEmpty(str)) {
            return;
        }
        throw new IllegalArgumentException("Given String is empty or null");
    }

    public static void e(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return;
        }
        throw new IllegalArgumentException(str);
    }

    public static void f(String str) {
        boolean z5;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            return;
        }
        throw new IllegalStateException(str);
    }

    @EnsuresNonNull({"#1"})
    public static void g(Object obj) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException("null reference");
    }

    @EnsuresNonNull({"#1"})
    public static void h(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException(str);
    }

    public static void i(String str, boolean z5) {
        if (z5) {
            return;
        }
        throw new IllegalStateException(String.valueOf(str));
    }
}
