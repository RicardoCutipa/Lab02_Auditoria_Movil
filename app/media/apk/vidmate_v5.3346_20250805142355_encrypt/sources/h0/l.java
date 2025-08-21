package h0;

import android.content.Context;
import android.os.PowerManager;
import java.util.WeakHashMap;
/* compiled from: WakeLocks.java */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public static final String f1799a = x.h.b("WakeLocks");

    /* renamed from: b  reason: collision with root package name */
    public static final WeakHashMap<PowerManager.WakeLock, String> f1800b = new WeakHashMap<>();

    public static PowerManager.WakeLock a(Context context, String str) {
        String e = k3.e.e("WorkManager: ", str);
        PowerManager.WakeLock newWakeLock = ((PowerManager) context.getApplicationContext().getSystemService("power")).newWakeLock(1, e);
        WeakHashMap<PowerManager.WakeLock, String> weakHashMap = f1800b;
        synchronized (weakHashMap) {
            weakHashMap.put(newWakeLock, e);
        }
        return newWakeLock;
    }
}
