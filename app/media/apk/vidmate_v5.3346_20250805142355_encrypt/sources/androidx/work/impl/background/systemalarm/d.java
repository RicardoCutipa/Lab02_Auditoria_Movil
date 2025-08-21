package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import h0.i;
import h0.l;
import h0.q;
import java.util.ArrayList;
import java.util.Iterator;
import x.h;
import y.j;
/* compiled from: SystemAlarmDispatcher.java */
/* loaded from: classes.dex */
public final class d implements y.a {

    /* renamed from: k  reason: collision with root package name */
    public static final String f268k = h.b("SystemAlarmDispatcher");

    /* renamed from: a  reason: collision with root package name */
    public final Context f269a;

    /* renamed from: b  reason: collision with root package name */
    public final j0.a f270b;

    /* renamed from: c  reason: collision with root package name */
    public final q f271c;

    /* renamed from: d  reason: collision with root package name */
    public final y.c f272d;
    public final j e;

    /* renamed from: f  reason: collision with root package name */
    public final androidx.work.impl.background.systemalarm.a f273f;

    /* renamed from: g  reason: collision with root package name */
    public final Handler f274g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f275h;

    /* renamed from: i  reason: collision with root package name */
    public Intent f276i;

    /* renamed from: j  reason: collision with root package name */
    public c f277j;

    /* compiled from: SystemAlarmDispatcher.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d dVar;
            RunnableC0005d runnableC0005d;
            synchronized (d.this.f275h) {
                d dVar2 = d.this;
                dVar2.f276i = (Intent) dVar2.f275h.get(0);
            }
            Intent intent = d.this.f276i;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = d.this.f276i.getIntExtra("KEY_START_ID", 0);
                h a6 = h.a();
                String str = d.f268k;
                String.format("Processing command %s, %s", d.this.f276i, Integer.valueOf(intExtra));
                a6.getClass();
                PowerManager.WakeLock a7 = l.a(d.this.f269a, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    try {
                        h a8 = h.a();
                        String.format("Acquiring operation wake lock (%s) %s", action, a7);
                        a8.getClass();
                        a7.acquire();
                        d dVar3 = d.this;
                        dVar3.f273f.d(intExtra, dVar3.f276i, dVar3);
                        h a9 = h.a();
                        String.format("Releasing operation wake lock (%s) %s", action, a7);
                        a9.getClass();
                        a7.release();
                        dVar = d.this;
                        runnableC0005d = new RunnableC0005d(dVar);
                    } catch (Throwable th) {
                        h a10 = h.a();
                        String str2 = d.f268k;
                        String.format("Releasing operation wake lock (%s) %s", action, a7);
                        a10.getClass();
                        a7.release();
                        d dVar4 = d.this;
                        dVar4.e(new RunnableC0005d(dVar4));
                        throw th;
                    }
                } catch (Throwable unused) {
                    h a11 = h.a();
                    String str3 = d.f268k;
                    a11.getClass();
                    h a12 = h.a();
                    String.format("Releasing operation wake lock (%s) %s", action, a7);
                    a12.getClass();
                    a7.release();
                    dVar = d.this;
                    runnableC0005d = new RunnableC0005d(dVar);
                }
                dVar.e(runnableC0005d);
            }
        }
    }

    /* compiled from: SystemAlarmDispatcher.java */
    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final d f279a;

        /* renamed from: b  reason: collision with root package name */
        public final Intent f280b;

        /* renamed from: c  reason: collision with root package name */
        public final int f281c;

        public b(int i6, Intent intent, d dVar) {
            this.f279a = dVar;
            this.f280b = intent;
            this.f281c = i6;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f279a.b(this.f281c, this.f280b);
        }
    }

    /* compiled from: SystemAlarmDispatcher.java */
    /* loaded from: classes.dex */
    public interface c {
    }

    /* compiled from: SystemAlarmDispatcher.java */
    /* renamed from: androidx.work.impl.background.systemalarm.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class RunnableC0005d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final d f282a;

        public RunnableC0005d(d dVar) {
            this.f282a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z5;
            d dVar = this.f282a;
            dVar.getClass();
            h.a().getClass();
            dVar.c();
            synchronized (dVar.f275h) {
                boolean z6 = true;
                if (dVar.f276i != null) {
                    h a6 = h.a();
                    String.format("Removing command %s", dVar.f276i);
                    a6.getClass();
                    if (((Intent) dVar.f275h.remove(0)).equals(dVar.f276i)) {
                        dVar.f276i = null;
                    } else {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                }
                i iVar = ((j0.b) dVar.f270b).f1986a;
                androidx.work.impl.background.systemalarm.a aVar = dVar.f273f;
                synchronized (aVar.f255c) {
                    if (!aVar.f254b.isEmpty()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
                if (!z5 && dVar.f275h.isEmpty()) {
                    synchronized (iVar.f1789c) {
                        if (iVar.f1787a.isEmpty()) {
                            z6 = false;
                        }
                    }
                    if (!z6) {
                        h.a().getClass();
                        c cVar = dVar.f277j;
                        if (cVar != null) {
                            ((SystemAlarmService) cVar).b();
                        }
                    }
                }
                if (!dVar.f275h.isEmpty()) {
                    dVar.f();
                }
            }
        }
    }

    public d(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f269a = applicationContext;
        this.f273f = new androidx.work.impl.background.systemalarm.a(applicationContext);
        this.f271c = new q();
        j b6 = j.b(context);
        this.e = b6;
        y.c cVar = b6.f4718f;
        this.f272d = cVar;
        this.f270b = b6.f4717d;
        cVar.b(this);
        this.f275h = new ArrayList();
        this.f276i = null;
        this.f274g = new Handler(Looper.getMainLooper());
    }

    @Override // y.a
    public final void a(String str, boolean z5) {
        Context context = this.f269a;
        String str2 = androidx.work.impl.background.systemalarm.a.f252d;
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z5);
        e(new b(0, intent, this));
    }

    public final void b(int i6, Intent intent) {
        h a6 = h.a();
        String str = f268k;
        boolean z5 = false;
        String.format("Adding command %s (%s)", intent, Integer.valueOf(i6));
        a6.getClass();
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            h.a().c(str, "Unknown command. Ignoring", new Throwable[0]);
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            c();
            synchronized (this.f275h) {
                Iterator it = this.f275h.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                        z5 = true;
                        break;
                    }
                }
            }
            if (z5) {
                return;
            }
        }
        intent.putExtra("KEY_START_ID", i6);
        synchronized (this.f275h) {
            boolean z6 = !this.f275h.isEmpty();
            this.f275h.add(intent);
            if (!z6) {
                f();
            }
        }
    }

    public final void c() {
        if (this.f274g.getLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Needs to be invoked on the main thread.");
    }

    public final void d() {
        h.a().getClass();
        y.c cVar = this.f272d;
        synchronized (cVar.f4694k) {
            cVar.f4693j.remove(this);
        }
        q qVar = this.f271c;
        if (!qVar.f1818a.isShutdown()) {
            qVar.f1818a.shutdownNow();
        }
        this.f277j = null;
    }

    public final void e(Runnable runnable) {
        this.f274g.post(runnable);
    }

    public final void f() {
        c();
        PowerManager.WakeLock a6 = l.a(this.f269a, "ProcessCommand");
        try {
            a6.acquire();
            ((j0.b) this.e.f4717d).a(new a());
        } finally {
            a6.release();
        }
    }
}
