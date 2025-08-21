package w0;

import a1.n;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j1.c;
import j1.d;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;
import k3.e;
import x0.f;
import x0.g;
@ParametersAreNonnullByDefault
/* loaded from: classes.dex */
public final class a {
    @GuardedBy("this")

    /* renamed from: a  reason: collision with root package name */
    public x0.a f4565a;
    @GuardedBy("this")

    /* renamed from: b  reason: collision with root package name */
    public j1.b f4566b;
    @GuardedBy("this")

    /* renamed from: c  reason: collision with root package name */
    public boolean f4567c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f4568d = new Object();
    @GuardedBy("mAutoDisconnectTaskLock")
    public b e;
    @GuardedBy("this")

    /* renamed from: f  reason: collision with root package name */
    public final Context f4569f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f4570g;

    /* renamed from: h  reason: collision with root package name */
    public final long f4571h;

    /* renamed from: w0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0062a {

        /* renamed from: a  reason: collision with root package name */
        public final String f4572a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f4573b;

        public C0062a(String str, boolean z5) {
            this.f4572a = str;
            this.f4573b = z5;
        }

        public final String toString() {
            String str = this.f4572a;
            boolean z5 = this.f4573b;
            StringBuilder sb = new StringBuilder(e.c(str, 7));
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z5);
            return sb.toString();
        }
    }

    /* loaded from: classes.dex */
    public static class b extends Thread {

        /* renamed from: a  reason: collision with root package name */
        public WeakReference<a> f4574a;

        /* renamed from: b  reason: collision with root package name */
        public long f4575b;

        /* renamed from: c  reason: collision with root package name */
        public CountDownLatch f4576c = new CountDownLatch(1);

        /* renamed from: d  reason: collision with root package name */
        public boolean f4577d = false;

        public b(a aVar, long j6) {
            this.f4574a = new WeakReference<>(aVar);
            this.f4575b = j6;
            start();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            a aVar;
            try {
                if (!this.f4576c.await(this.f4575b, TimeUnit.MILLISECONDS) && (aVar = this.f4574a.get()) != null) {
                    aVar.a();
                    this.f4577d = true;
                }
            } catch (InterruptedException unused) {
                a aVar2 = this.f4574a.get();
                if (aVar2 != null) {
                    aVar2.a();
                    this.f4577d = true;
                }
            }
        }
    }

    public a(Context context, boolean z5, boolean z6) {
        Context applicationContext;
        n.g(context);
        if (z5 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f4569f = context;
        this.f4567c = false;
        this.f4571h = -1L;
        this.f4570g = z6;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:12:0x0023, B:15:0x002b), top: B:50:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #5 {all -> 0x004c, blocks: (B:21:0x003c, B:24:0x0044), top: B:58:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #0 {all -> 0x0062, blocks: (B:30:0x0053, B:33:0x005b), top: B:48:0x0053 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static w0.a.C0062a b(android.content.Context r14) {
        /*
            java.lang.String r0 = "GmscoreFlag"
            java.lang.String r1 = "Error while reading from SharedPreferences "
            s0.h r2 = new s0.h
            r2.<init>(r14)
            java.lang.String r3 = "gads:ad_id_app_context:enabled"
            r4 = 0
            java.lang.Object r5 = r2.f4346b     // Catch: java.lang.Throwable -> L1b
            r6 = r5
            android.content.SharedPreferences r6 = (android.content.SharedPreferences) r6     // Catch: java.lang.Throwable -> L1b
            if (r6 != 0) goto L14
            goto L1f
        L14:
            android.content.SharedPreferences r5 = (android.content.SharedPreferences) r5     // Catch: java.lang.Throwable -> L1b
            boolean r3 = r5.getBoolean(r3, r4)     // Catch: java.lang.Throwable -> L1b
            goto L20
        L1b:
            r3 = move-exception
            android.util.Log.w(r0, r1, r3)
        L1f:
            r3 = 0
        L20:
            java.lang.String r5 = "gads:ad_id_app_context:ping_ratio"
            r6 = 0
            java.lang.Object r7 = r2.f4346b     // Catch: java.lang.Throwable -> L33
            r8 = r7
            android.content.SharedPreferences r8 = (android.content.SharedPreferences) r8     // Catch: java.lang.Throwable -> L33
            if (r8 != 0) goto L2b
            goto L37
        L2b:
            android.content.SharedPreferences r7 = (android.content.SharedPreferences) r7     // Catch: java.lang.Throwable -> L33
            float r5 = r7.getFloat(r5, r6)     // Catch: java.lang.Throwable -> L33
            r12 = r5
            goto L38
        L33:
            r5 = move-exception
            android.util.Log.w(r0, r1, r5)
        L37:
            r12 = 0
        L38:
            java.lang.String r5 = "gads:ad_id_use_shared_preference:experiment_id"
            java.lang.String r6 = ""
            java.lang.Object r7 = r2.f4346b     // Catch: java.lang.Throwable -> L4c
            r8 = r7
            android.content.SharedPreferences r8 = (android.content.SharedPreferences) r8     // Catch: java.lang.Throwable -> L4c
            if (r8 != 0) goto L44
            goto L50
        L44:
            android.content.SharedPreferences r7 = (android.content.SharedPreferences) r7     // Catch: java.lang.Throwable -> L4c
            java.lang.String r5 = r7.getString(r5, r6)     // Catch: java.lang.Throwable -> L4c
            r13 = r5
            goto L51
        L4c:
            r5 = move-exception
            android.util.Log.w(r0, r1, r5)
        L50:
            r13 = r6
        L51:
            java.lang.String r5 = "gads:ad_id_use_persistent_service:enabled"
            java.lang.Object r2 = r2.f4346b     // Catch: java.lang.Throwable -> L62
            r6 = r2
            android.content.SharedPreferences r6 = (android.content.SharedPreferences) r6     // Catch: java.lang.Throwable -> L62
            if (r6 != 0) goto L5b
            goto L66
        L5b:
            android.content.SharedPreferences r2 = (android.content.SharedPreferences) r2     // Catch: java.lang.Throwable -> L62
            boolean r4 = r2.getBoolean(r5, r4)     // Catch: java.lang.Throwable -> L62
            goto L66
        L62:
            r2 = move-exception
            android.util.Log.w(r0, r1, r2)
        L66:
            w0.a r0 = new w0.a
            r0.<init>(r14, r3, r4)
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L88
            r0.f()     // Catch: java.lang.Throwable -> L88
            w0.a$a r14 = r0.c()     // Catch: java.lang.Throwable -> L88
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L88
            long r8 = r4 - r1
            r11 = 0
            r5 = r14
            r6 = r3
            r7 = r12
            r10 = r13
            g(r5, r6, r7, r8, r10, r11)     // Catch: java.lang.Throwable -> L88
            r0.a()
            return r14
        L88:
            r14 = move-exception
            r5 = 0
            r8 = -1
            r6 = r3
            r7 = r12
            r10 = r13
            r11 = r14
            g(r5, r6, r7, r8, r10, r11)     // Catch: java.lang.Throwable -> L94
            throw r14     // Catch: java.lang.Throwable -> L94
        L94:
            r14 = move-exception
            r0.a()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.a.b(android.content.Context):w0.a$a");
    }

    public static j1.b d(x0.a aVar) {
        try {
            IBinder a6 = aVar.a(TimeUnit.MILLISECONDS);
            int i6 = c.f1991a;
            IInterface queryLocalInterface = a6.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            if (queryLocalInterface instanceof j1.b) {
                return (j1.b) queryLocalInterface;
            }
            return new d(a6);
        } catch (InterruptedException unused) {
            throw new IOException("Interrupted exception");
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    public static x0.a e(Context context, boolean z5) {
        String str;
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            int b6 = f.f4649b.b(context, 12451000);
            if (b6 != 0 && b6 != 2) {
                throw new IOException("Google Play services not available");
            }
            if (z5) {
                str = "com.google.android.gms.ads.identifier.service.PERSISTENT_START";
            } else {
                str = "com.google.android.gms.ads.identifier.service.START";
            }
            x0.a aVar = new x0.a();
            Intent intent = new Intent(str);
            intent.setPackage("com.google.android.gms");
            try {
                d1.a.b().getClass();
                if (d1.a.c(context, intent, aVar, 1)) {
                    return aVar;
                }
                throw new IOException("Connection failure");
            } catch (Throwable th) {
                throw new IOException(th);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            throw new g();
        }
    }

    public static void g(C0062a c0062a, boolean z5, float f6, long j6, String str, Throwable th) {
        Object obj;
        String str2;
        if (Math.random() > f6) {
            return;
        }
        HashMap hashMap = new HashMap();
        String str3 = "1";
        if (z5) {
            obj = "1";
        } else {
            obj = "0";
        }
        hashMap.put("app_context", obj);
        if (c0062a != null) {
            if (!c0062a.f4573b) {
                str3 = "0";
            }
            hashMap.put("limit_ad_tracking", str3);
        }
        if (c0062a != null && (str2 = c0062a.f4572a) != null) {
            hashMap.put("ad_id_size", Integer.toString(str2.length()));
        }
        if (th != null) {
            hashMap.put("error", th.getClass().getName());
        }
        if (str != null && !str.isEmpty()) {
            hashMap.put("experiment_id", str);
        }
        hashMap.put("tag", "AdvertisingIdClient");
        hashMap.put("time_spent", Long.toString(j6));
        new w0.b(hashMap).start();
    }

    public final void a() {
        n.f("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f4569f != null && this.f4565a != null) {
                try {
                    if (this.f4567c) {
                        d1.a b6 = d1.a.b();
                        Context context = this.f4569f;
                        x0.a aVar = this.f4565a;
                        b6.getClass();
                        context.unbindService(aVar);
                    }
                } catch (Throwable unused) {
                }
                this.f4567c = false;
                this.f4566b = null;
                this.f4565a = null;
            }
        }
    }

    public final C0062a c() {
        C0062a c0062a;
        n.f("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (!this.f4567c) {
                synchronized (this.f4568d) {
                    b bVar = this.e;
                    if (bVar == null || !bVar.f4577d) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    f();
                    if (!this.f4567c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                } catch (Exception e) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                }
            }
            n.g(this.f4565a);
            n.g(this.f4566b);
            try {
                c0062a = new C0062a(this.f4566b.getId(), this.f4566b.b());
            } catch (RemoteException unused) {
                throw new IOException("Remote exception");
            }
        }
        h();
        return c0062a;
    }

    public final void f() {
        n.f("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f4567c) {
                a();
            }
            x0.a e = e(this.f4569f, this.f4570g);
            this.f4565a = e;
            this.f4566b = d(e);
            this.f4567c = true;
        }
    }

    public final void finalize() {
        a();
        super.finalize();
    }

    public final void h() {
        synchronized (this.f4568d) {
            b bVar = this.e;
            if (bVar != null) {
                bVar.f4576c.countDown();
                try {
                    this.e.join();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f4571h > 0) {
                this.e = new b(this, this.f4571h);
            }
        }
    }
}
