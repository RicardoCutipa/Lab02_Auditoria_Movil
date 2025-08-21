package o;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes3.dex */
public final class x26 {
    public static final a f = new a(null);
    public final String a = "PreloadNetDataManager";
    public final Handler b = new Handler(Looper.getMainLooper());
    public final ConcurrentHashMap c = new ConcurrentHashMap();
    public final ConcurrentHashMap d = new ConcurrentHashMap();
    public final ConcurrentHashMap e = new ConcurrentHashMap();

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final x26 a() {
            return b.a.a();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public static final b a = new b();
        public static final x26 b = new x26();

        public final x26 a() {
            return b;
        }
    }

    public static final void c(x26 x26Var, String str, Object obj) {
        cr3.f(x26Var, "this$0");
        cr3.f(str, "$id");
        j58.a(x26Var.d.get(str));
    }

    public final void b(final String str, final Object obj) {
        cr3.f(str, "id");
        this.e.put(str, obj);
        this.b.post(new Runnable() { // from class: o.w26
            @Override // java.lang.Runnable
            public final void run() {
                x26.c(x26.this, str, obj);
            }
        });
        String str2 = this.a;
        Log.d(str2, "addLoadedData: " + str);
    }

    public final void d(b36 b36Var) {
        cr3.f(b36Var, "task");
        this.c.put(b36Var.b(), b36Var);
        String str = this.a;
        Log.d(str, "addPreloadTask: " + b36Var.b());
    }
}
