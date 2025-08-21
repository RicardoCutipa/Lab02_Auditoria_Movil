package j2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class y implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2071a;

    /* renamed from: b  reason: collision with root package name */
    public final Intent f2072b;

    /* renamed from: c  reason: collision with root package name */
    public final ScheduledExecutorService f2073c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayDeque f2074d;
    public v e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2075f;

    public y(Context context) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(0, new f1.a("Firebase-FirebaseInstanceIdServiceConnection"));
        this.f2074d = new ArrayDeque();
        this.f2075f = false;
        Context applicationContext = context.getApplicationContext();
        this.f2071a = applicationContext;
        this.f2072b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.f2073c = scheduledThreadPoolExecutor;
    }

    public final synchronized void a() {
        Log.isLoggable("FirebaseInstanceId", 3);
        while (!this.f2074d.isEmpty()) {
            Log.isLoggable("FirebaseInstanceId", 3);
            v vVar = this.e;
            if (vVar != null && vVar.isBinderAlive()) {
                Log.isLoggable("FirebaseInstanceId", 3);
                this.e.a((x) this.f2074d.poll());
            } else {
                Log.isLoggable("FirebaseInstanceId", 3);
                if (!this.f2075f) {
                    this.f2075f = true;
                    try {
                        d1.a b6 = d1.a.b();
                        Context context = this.f2071a;
                        Intent intent = this.f2072b;
                        b6.getClass();
                        if (d1.a.a(context, intent, this, 65)) {
                            return;
                        }
                    } catch (SecurityException unused) {
                    }
                    this.f2075f = false;
                    while (!this.f2074d.isEmpty()) {
                        ((x) this.f2074d.poll()).f2070b.c(null);
                    }
                }
                return;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.isLoggable("FirebaseInstanceId", 3);
        this.f2075f = false;
        if (!(iBinder instanceof v)) {
            while (!this.f2074d.isEmpty()) {
                ((x) this.f2074d.poll()).f2070b.c(null);
            }
            return;
        }
        this.e = (v) iBinder;
        a();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.isLoggable("FirebaseInstanceId", 3);
        a();
    }
}
