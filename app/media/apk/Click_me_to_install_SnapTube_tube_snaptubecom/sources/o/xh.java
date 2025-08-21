package o;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.Callable;
/* loaded from: classes5.dex */
public abstract class xh {
    public static final iu6 a = pm6.d(new a());

    /* loaded from: classes5.dex */
    public static class a implements Callable {
        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public iu6 call() {
            return b.a;
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public static final iu6 a = new i13(new Handler(Looper.getMainLooper()), false);
    }

    public static iu6 a(Looper looper) {
        return b(looper, false);
    }

    public static iu6 b(Looper looper, boolean z) {
        if (looper != null) {
            int i = Build.VERSION.SDK_INT;
            if (z && i < 22) {
                Message obtain = Message.obtain();
                try {
                    obtain.setAsynchronous(true);
                } catch (NoSuchMethodError unused) {
                    z = false;
                }
                obtain.recycle();
            }
            return new i13(new Handler(looper), z);
        }
        throw new NullPointerException("looper == null");
    }

    public static iu6 c() {
        return pm6.e(a);
    }
}
