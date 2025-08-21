package g1;

import android.content.Context;
import e1.e;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static Context f1482a;

    /* renamed from: b  reason: collision with root package name */
    public static Boolean f1483b;

    public static synchronized boolean a(Context context) {
        Boolean bool;
        synchronized (a.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = f1482a;
            if (context2 != null && (bool = f1483b) != null && context2 == applicationContext) {
                return bool.booleanValue();
            }
            f1483b = null;
            if (e.a()) {
                f1483b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
            } else {
                try {
                    context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                    f1483b = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    f1483b = Boolean.FALSE;
                }
            }
            f1482a = applicationContext;
            return f1483b.booleanValue();
        }
    }
}
