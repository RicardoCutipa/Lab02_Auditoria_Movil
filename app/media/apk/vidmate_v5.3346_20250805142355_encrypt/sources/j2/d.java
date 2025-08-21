package j2;

import android.content.Context;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class d {
    @GuardedBy("MessengerIpcClient.class")
    public static d e;

    /* renamed from: a  reason: collision with root package name */
    public final Context f2001a;

    /* renamed from: b  reason: collision with root package name */
    public final ScheduledExecutorService f2002b;
    @GuardedBy("this")

    /* renamed from: c  reason: collision with root package name */
    public e f2003c = new e(this);
    @GuardedBy("this")

    /* renamed from: d  reason: collision with root package name */
    public int f2004d = 1;

    public d(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f2002b = scheduledExecutorService;
        this.f2001a = context.getApplicationContext();
    }

    public static synchronized d a(Context context) {
        d dVar;
        synchronized (d.class) {
            if (e == null) {
                e = new d(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new f1.a("MessengerIpcClient"))));
            }
            dVar = e;
        }
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized s1.u b(h hVar) {
        Log.isLoggable("MessengerIpcClient", 3);
        if (!this.f2003c.b(hVar)) {
            e eVar = new e(this);
            this.f2003c = eVar;
            eVar.b(hVar);
        }
        return hVar.f2031b.f4360a;
    }
}
