package n1;

import android.content.Context;
import android.os.Build;
import android.os.StrictMode;
import d.e;
import java.util.Iterator;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class q1 implements h1 {

    /* renamed from: b  reason: collision with root package name */
    public static final d.b f3002b = new d.b();

    /* renamed from: a  reason: collision with root package name */
    public volatile Map<String, ?> f3003a;

    public static q1 a(Context context) {
        boolean z5;
        q1 q1Var;
        int i6 = b1.f2746a;
        if (Build.VERSION.SDK_INT >= 24) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            synchronized (q1.class) {
                q1Var = (q1) f3002b.get(null);
                if (q1Var == null) {
                    StrictMode.allowThreadDiskReads();
                    throw null;
                }
            }
            return q1Var;
        }
        throw null;
    }

    public static synchronized void b() {
        synchronized (q1.class) {
            Iterator it = ((e.C0016e) f3002b.values()).iterator();
            if (!it.hasNext()) {
                f3002b.clear();
            } else {
                q1 q1Var = (q1) it.next();
                q1Var.getClass();
                q1Var.getClass();
                throw null;
            }
        }
    }

    @Override // n1.h1
    public final Object h(String str) {
        Map<String, ?> map = this.f3003a;
        if (map != null) {
            if (map != null) {
                return map.get(str);
            }
            return null;
        }
        throw null;
    }
}
