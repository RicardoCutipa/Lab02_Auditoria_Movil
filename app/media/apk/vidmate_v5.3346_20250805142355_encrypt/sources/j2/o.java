package j2;

import android.content.Context;
import android.util.Log;
import java.util.ArrayDeque;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class o {
    public static o e;
    @GuardedBy("this")

    /* renamed from: a  reason: collision with root package name */
    public String f2050a = null;

    /* renamed from: b  reason: collision with root package name */
    public Boolean f2051b = null;

    /* renamed from: c  reason: collision with root package name */
    public Boolean f2052c = null;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayDeque f2053d = new ArrayDeque();

    public static synchronized o a() {
        o oVar;
        synchronized (o.class) {
            if (e == null) {
                e = new o();
            }
            oVar = e;
        }
        return oVar;
    }

    public final boolean b(Context context) {
        boolean z5;
        if (this.f2051b == null) {
            if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.f2051b = Boolean.valueOf(z5);
        }
        if (!this.f2051b.booleanValue()) {
            Log.isLoggable("FirebaseInstanceId", 3);
        }
        return this.f2051b.booleanValue();
    }

    public final boolean c(Context context) {
        boolean z5;
        if (this.f2052c == null) {
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.f2052c = Boolean.valueOf(z5);
        }
        if (!this.f2051b.booleanValue()) {
            Log.isLoggable("FirebaseInstanceId", 3);
        }
        return this.f2052c.booleanValue();
    }
}
