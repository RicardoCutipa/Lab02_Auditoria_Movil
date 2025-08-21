package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.dywx.dyframework.storage.mmkv.SharedPreferencesLazyProxy;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
/* loaded from: classes2.dex */
public class tg4 {
    public static volatile tg4 b;
    public ConcurrentHashMap a = new ConcurrentHashMap();

    public static tg4 b() {
        if (b == null) {
            synchronized (tg4.class) {
                try {
                    if (b == null) {
                        b = new tg4();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public static /* synthetic */ SharedPreferencesLazyProxy e(Context context, String str, int i, String str2) {
        boolean z;
        if (i == 4) {
            z = true;
        } else {
            z = false;
        }
        return new SharedPreferencesLazyProxy(context, str, z);
    }

    public qg4 c(Context context, String str, int i) {
        return ((SharedPreferencesLazyProxy) d(context, str, i)).d();
    }

    public SharedPreferences d(final Context context, final String str, final int i) {
        boolean z;
        Object computeIfAbsent;
        SharedPreferencesLazyProxy sharedPreferencesLazyProxy = (SharedPreferencesLazyProxy) this.a.get(str);
        if (sharedPreferencesLazyProxy != null) {
            return sharedPreferencesLazyProxy;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            computeIfAbsent = this.a.computeIfAbsent(str, new Function() { // from class: o.sg4
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    SharedPreferencesLazyProxy e;
                    e = tg4.e(context, str, i, (String) obj);
                    return e;
                }
            });
            return (SharedPreferences) computeIfAbsent;
        }
        ConcurrentHashMap concurrentHashMap = this.a;
        if (i == 4) {
            z = true;
        } else {
            z = false;
        }
        SharedPreferencesLazyProxy sharedPreferencesLazyProxy2 = (SharedPreferencesLazyProxy) concurrentHashMap.putIfAbsent(str, new SharedPreferencesLazyProxy(context, str, z));
        if (sharedPreferencesLazyProxy2 == null) {
            return (SharedPreferences) this.a.get(str);
        }
        return sharedPreferencesLazyProxy2;
    }
}
