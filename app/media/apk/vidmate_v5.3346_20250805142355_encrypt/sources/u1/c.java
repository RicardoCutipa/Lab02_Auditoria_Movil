package u1;

import a1.m;
import a1.n;
import a2.k;
import a2.q;
import a2.r;
import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import com.bytedance.boost_multidex.Constants;
import d.e;
import e1.f;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.concurrent.GuardedBy;
import z0.a;
/* compiled from: FirebaseApp.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: i  reason: collision with root package name */
    public static final Object f4485i = new Object();

    /* renamed from: j  reason: collision with root package name */
    public static final ExecutorC0059c f4486j = new ExecutorC0059c();
    @GuardedBy("LOCK")

    /* renamed from: k  reason: collision with root package name */
    public static final d.b f4487k = new d.b();

    /* renamed from: a  reason: collision with root package name */
    public final Context f4488a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4489b;

    /* renamed from: c  reason: collision with root package name */
    public final e f4490c;

    /* renamed from: d  reason: collision with root package name */
    public final k f4491d;

    /* renamed from: g  reason: collision with root package name */
    public final r<q2.a> f4493g;
    public final AtomicBoolean e = new AtomicBoolean(false);

    /* renamed from: f  reason: collision with root package name */
    public final AtomicBoolean f4492f = new AtomicBoolean();

    /* renamed from: h  reason: collision with root package name */
    public final CopyOnWriteArrayList f4494h = new CopyOnWriteArrayList();

    /* compiled from: FirebaseApp.java */
    /* loaded from: classes.dex */
    public interface a {
        void a();
    }

    /* compiled from: FirebaseApp.java */
    @TargetApi(Constants.MIN_SDK_VERSION)
    /* loaded from: classes.dex */
    public static class b implements a.InterfaceC0068a {

        /* renamed from: a  reason: collision with root package name */
        public static AtomicReference<b> f4495a = new AtomicReference<>();

        @Override // z0.a.InterfaceC0068a
        public final void a(boolean z5) {
            synchronized (c.f4485i) {
                Iterator it = new ArrayList(c.f4487k.values()).iterator();
                while (it.hasNext()) {
                    c cVar = (c) it.next();
                    if (cVar.e.get()) {
                        Iterator it2 = cVar.f4494h.iterator();
                        while (it2.hasNext()) {
                            ((a) it2.next()).a();
                        }
                    }
                }
            }
        }
    }

    /* compiled from: FirebaseApp.java */
    /* renamed from: u1.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class ExecutorC0059c implements Executor {

        /* renamed from: a  reason: collision with root package name */
        public static final Handler f4496a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            f4496a.post(runnable);
        }
    }

    /* compiled from: FirebaseApp.java */
    @TargetApi(24)
    /* loaded from: classes.dex */
    public static class d extends BroadcastReceiver {

        /* renamed from: b  reason: collision with root package name */
        public static AtomicReference<d> f4497b = new AtomicReference<>();

        /* renamed from: a  reason: collision with root package name */
        public final Context f4498a;

        public d(Context context) {
            this.f4498a = context;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            synchronized (c.f4485i) {
                Iterator it = ((e.C0016e) c.f4487k.values()).iterator();
                while (it.hasNext()) {
                    ((c) it.next()).e();
                }
            }
            this.f4498a.unregisterReceiver(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(final android.content.Context r12, u1.e r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.c.<init>(android.content.Context, u1.e, java.lang.String):void");
    }

    public static c c() {
        c cVar;
        synchronized (f4485i) {
            cVar = (c) f4487k.get("[DEFAULT]");
            if (cVar == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + f.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return cVar;
    }

    public static c f(Context context, e eVar) {
        c cVar;
        boolean z5;
        AtomicReference<b> atomicReference = b.f4495a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            if (b.f4495a.get() == null) {
                b bVar = new b();
                AtomicReference<b> atomicReference2 = b.f4495a;
                while (true) {
                    if (atomicReference2.compareAndSet(null, bVar)) {
                        z5 = true;
                        break;
                    } else if (atomicReference2.get() != null) {
                        z5 = false;
                        break;
                    }
                }
                if (z5) {
                    z0.a aVar = z0.a.e;
                    synchronized (aVar) {
                        if (!aVar.f4821d) {
                            application.registerActivityLifecycleCallbacks(aVar);
                            application.registerComponentCallbacks(aVar);
                            aVar.f4821d = true;
                        }
                    }
                    aVar.getClass();
                    synchronized (aVar) {
                        aVar.f4820c.add(bVar);
                    }
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f4485i) {
            d.b bVar2 = f4487k;
            n.i("FirebaseApp name [DEFAULT] already exists!", true ^ bVar2.containsKey("[DEFAULT]"));
            n.h(context, "Application context cannot be null.");
            cVar = new c(context, eVar, "[DEFAULT]");
            bVar2.put("[DEFAULT]", cVar);
        }
        cVar.e();
        return cVar;
    }

    public static void g(Context context) {
        synchronized (f4485i) {
            if (f4487k.containsKey("[DEFAULT]")) {
                c();
                return;
            }
            e a6 = e.a(context);
            if (a6 == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
            } else {
                f(context, a6);
            }
        }
    }

    public final void a() {
        n.i("FirebaseApp was deleted", !this.f4492f.get());
    }

    public final <T> T b(Class<T> cls) {
        a();
        return (T) this.f4491d.a(cls);
    }

    public final String d() {
        String encodeToString;
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.f4489b.getBytes(Charset.defaultCharset());
        String str = null;
        if (bytes == null) {
            encodeToString = null;
        } else {
            encodeToString = Base64.encodeToString(bytes, 11);
        }
        sb.append(encodeToString);
        sb.append("+");
        a();
        byte[] bytes2 = this.f4490c.f4500b.getBytes(Charset.defaultCharset());
        if (bytes2 != null) {
            str = Base64.encodeToString(bytes2, 11);
        }
        sb.append(str);
        return sb.toString();
    }

    public final void e() {
        boolean z5;
        ArrayDeque<h2.a> arrayDeque;
        Set<Map.Entry> entrySet;
        boolean z6;
        boolean z7;
        Context context = this.f4488a;
        boolean z8 = true;
        if (Build.VERSION.SDK_INT >= 24) {
            z5 = j.c.a(context);
        } else {
            z5 = true;
        }
        if (!z5) {
            Context context2 = this.f4488a;
            if (d.f4497b.get() == null) {
                d dVar = new d(context2);
                AtomicReference<d> atomicReference = d.f4497b;
                while (true) {
                    if (atomicReference.compareAndSet(null, dVar)) {
                        break;
                    } else if (atomicReference.get() != null) {
                        z8 = false;
                        break;
                    }
                }
                if (z8) {
                    context2.registerReceiver(dVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                    return;
                }
                return;
            }
            return;
        }
        k kVar = this.f4491d;
        a();
        boolean equals = "[DEFAULT]".equals(this.f4489b);
        for (Map.Entry entry : kVar.f114a.entrySet()) {
            r rVar = (r) entry.getValue();
            int i6 = ((a2.d) entry.getKey()).f101c;
            if (i6 == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (!z6) {
                if (i6 == 2) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7 && equals) {
                }
            }
            rVar.get();
        }
        q qVar = kVar.f117d;
        synchronized (qVar) {
            try {
                arrayDeque = qVar.f128b;
                if (arrayDeque != null) {
                    qVar.f128b = null;
                } else {
                    arrayDeque = null;
                }
            } finally {
            }
        }
        if (arrayDeque != null) {
            for (h2.a aVar : arrayDeque) {
                aVar.getClass();
                synchronized (qVar) {
                    ArrayDeque arrayDeque2 = qVar.f128b;
                    if (arrayDeque2 != null) {
                        arrayDeque2.add(aVar);
                    } else {
                        synchronized (qVar) {
                            Map map = (Map) qVar.f127a.get(null);
                            if (map == null) {
                                entrySet = Collections.emptySet();
                            } else {
                                entrySet = map.entrySet();
                            }
                        }
                        for (Map.Entry entry2 : entrySet) {
                            ((Executor) entry2.getValue()).execute(new z0.k(entry2, aVar, 12));
                        }
                    }
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        String str = this.f4489b;
        c cVar = (c) obj;
        cVar.a();
        return str.equals(cVar.f4489b);
    }

    public final boolean h() {
        boolean z5;
        a();
        q2.a aVar = this.f4493g.get();
        synchronized (aVar) {
            z5 = aVar.f4117b;
        }
        return z5;
    }

    public final int hashCode() {
        return this.f4489b.hashCode();
    }

    public final String toString() {
        m.a aVar = new m.a(this);
        aVar.a(this.f4489b, "name");
        aVar.a(this.f4490c, "options");
        return aVar.toString();
    }
}
