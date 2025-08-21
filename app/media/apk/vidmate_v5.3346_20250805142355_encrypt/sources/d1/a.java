package d1;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import java.util.Collections;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class a {
    public static final Object e = new Object();

    /* renamed from: f  reason: collision with root package name */
    public static volatile a f1121f;

    /* renamed from: a  reason: collision with root package name */
    public final List<String> f1122a = Collections.emptyList();

    /* renamed from: b  reason: collision with root package name */
    public final List<String> f1123b = Collections.emptyList();

    /* renamed from: c  reason: collision with root package name */
    public final List<String> f1124c = Collections.emptyList();

    /* renamed from: d  reason: collision with root package name */
    public final List<String> f1125d = Collections.emptyList();

    public static boolean a(Context context, Intent intent, ServiceConnection serviceConnection, int i6) {
        context.getClass();
        return c(context, intent, serviceConnection, i6);
    }

    public static a b() {
        if (f1121f == null) {
            synchronized (e) {
                if (f1121f == null) {
                    f1121f = new a();
                }
            }
        }
        return f1121f;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c(android.content.Context r3, android.content.Intent r4, android.content.ServiceConnection r5, int r6) {
        /*
            android.content.ComponentName r0 = r4.getComponent()
            r1 = 0
            if (r0 != 0) goto L8
            goto L23
        L8:
            java.lang.String r0 = r0.getPackageName()
            java.lang.String r2 = "com.google.android.gms"
            r2.equals(r0)
            g1.b r2 = g1.c.a(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L22
            android.content.pm.ApplicationInfo r0 = r2.a(r0, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L22
            int r0 = r0.flags     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L22
            r2 = 2097152(0x200000, float:2.938736E-39)
            r0 = r0 & r2
            if (r0 == 0) goto L23
            r0 = 1
            goto L24
        L22:
        L23:
            r0 = 0
        L24:
            if (r0 == 0) goto L2e
            java.lang.String r3 = "ConnectionTracker"
            java.lang.String r4 = "Attempted to bind to a service in a STOPPED package."
            android.util.Log.w(r3, r4)
            return r1
        L2e:
            boolean r3 = r3.bindService(r4, r5, r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.a.c(android.content.Context, android.content.Intent, android.content.ServiceConnection, int):boolean");
    }
}
