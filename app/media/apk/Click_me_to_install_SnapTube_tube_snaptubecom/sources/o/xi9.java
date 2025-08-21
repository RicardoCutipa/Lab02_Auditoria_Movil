package o;

import android.content.Context;
import android.os.Build;
import java.util.concurrent.ConcurrentHashMap;
import o.j02;
/* loaded from: classes.dex */
public abstract class xi9 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static synchronized void a(Context context, com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar, j02.a aVar) {
        synchronized (xi9.class) {
            if (lcVar == null) {
                return;
            }
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    ConcurrentHashMap concurrentHashMap = a;
                    xz4 xz4Var = (xz4) concurrentHashMap.get(lcVar.Wd());
                    if (xz4Var == null) {
                        xz4Var = new xz4(context, lcVar);
                        concurrentHashMap.put(lcVar.Wd(), xz4Var);
                        lcVar.lc();
                        lcVar.Wd();
                    }
                    xz4Var.f(aVar);
                }
                lcVar.lc();
                lcVar.Wd();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized void b(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        synchronized (xi9.class) {
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    xz4 xz4Var = (xz4) a.remove(lcVar.Wd());
                    if (xz4Var != null) {
                        xz4Var.j(true);
                    }
                    lcVar.lc();
                    lcVar.Wd();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
