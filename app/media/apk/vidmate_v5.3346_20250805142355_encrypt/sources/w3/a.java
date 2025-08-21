package w3;

import android.os.Handler;
import android.os.Looper;
import k4.c;
/* compiled from: AndroidSchedulers.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final b f4582a;

    /* compiled from: AndroidSchedulers.java */
    /* renamed from: w3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0063a {

        /* renamed from: a  reason: collision with root package name */
        public static final b f4583a = new b(new Handler(Looper.getMainLooper()));
    }

    static {
        try {
            b bVar = C0063a.f4583a;
            if (bVar != null) {
                f4582a = bVar;
                return;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw c.a(th);
        }
    }
}
