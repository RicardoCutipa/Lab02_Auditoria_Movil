package o;

import android.content.Context;
import android.util.Log;
import com.bykv.vk.openvk.EW.EW.NP.NP.Zd;
import com.bytedance.sdk.component.utils.ypP;
import java.util.Set;
import o.ri9;
/* loaded from: classes.dex */
public abstract class tj9 {
    public static volatile ri9 a;
    public static volatile si9 b;
    public static volatile Context d;
    public static volatile boolean e;
    public static volatile boolean g;
    public static volatile Integer j;
    public static final boolean c = ypP.Zd();
    public static volatile boolean f = true;
    public static volatile int h = 0;
    public static volatile int i = 3;

    /* loaded from: classes.dex */
    public static class a implements ri9.f {
        @Override // o.ri9.f
        public void EW(String str) {
            if (tj9.c) {
                Log.i("TAG_PROXY_DiskLruCache", "new cache created: ".concat(String.valueOf(str)));
            }
        }

        @Override // o.ri9.f
        public void a(Set set) {
            tj9.b.f(set, 0);
            if (tj9.c) {
                Log.i("TAG_PROXY_DiskLruCache", "cache file removed, ".concat(String.valueOf(set)));
            }
        }
    }

    public static Context a() {
        return d;
    }

    public static void b(int i2) {
        h = i2;
    }

    public static void c(ri9 ri9Var, Context context) {
        if (ri9Var != null && context != null) {
            d = context.getApplicationContext();
            if (a != null) {
                return;
            }
            a = ri9Var;
            b = si9.d(context);
            a.i(new a());
            com.bykv.vk.openvk.EW.EW.NP.NP.c c2 = com.bykv.vk.openvk.EW.EW.NP.NP.c.c();
            c2.g(ri9Var);
            c2.h(b);
            Zd o2 = Zd.o();
            o2.f(ri9Var);
            o2.g(b);
            return;
        }
        throw new IllegalArgumentException("DiskLruCache and Context can't be null !!!");
    }

    public static void d(boolean z) {
        f = z;
    }

    public static ri9 e() {
        return a;
    }

    public static void f(boolean z) {
        g = z;
    }

    public static h05 h() {
        return null;
    }
}
