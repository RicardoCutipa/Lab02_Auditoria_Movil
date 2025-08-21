package j2;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;
import p1.x6;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class b implements s {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f1993c = new Object();
    @GuardedBy("lock")

    /* renamed from: d  reason: collision with root package name */
    public static y f1994d;

    /* renamed from: a  reason: collision with root package name */
    public final Context f1995a;

    /* renamed from: b  reason: collision with root package name */
    public final ExecutorService f1996b;

    public b(Context context, ThreadPoolExecutor threadPoolExecutor) {
        this.f1995a = context;
        this.f1996b = threadPoolExecutor;
    }

    public static s1.h<Integer> b(Context context, Intent intent) {
        y yVar;
        s1.u<Void> uVar;
        Log.isLoggable("FirebaseInstanceId", 3);
        synchronized (f1993c) {
            if (f1994d == null) {
                f1994d = new y(context);
            }
            yVar = f1994d;
        }
        synchronized (yVar) {
            Log.isLoggable("FirebaseInstanceId", 3);
            x xVar = new x(intent);
            ScheduledExecutorService scheduledExecutorService = yVar.f2073c;
            xVar.f2070b.f4360a.c(scheduledExecutorService, new a2.b(11, scheduledExecutorService.schedule(new r0.l(1, xVar), 9000L, TimeUnit.MILLISECONDS)));
            yVar.f2074d.add(xVar);
            yVar.a();
            uVar = xVar.f2070b.f4360a;
        }
        return uVar.f(z.f2076a, c1.a.f358g);
    }

    @Override // j2.s
    public final s1.h<Integer> a(Intent intent) {
        boolean z5;
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        boolean z6 = false;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = this.f1995a;
        if (e1.e.a() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z5 = true;
        } else {
            z5 = false;
        }
        if ((intent.getFlags() & 268435456) != 0) {
            z6 = true;
        }
        if (z5 && !z6) {
            return b(context, intent);
        }
        return s1.k.c(this.f1996b, new x6(context, intent)).h(this.f1996b, new p.f(9, context, intent));
    }
}
