package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.d;
import g0.o;
import h0.l;
import h0.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import x.h;
/* compiled from: DelayMetCommandHandler.java */
/* loaded from: classes.dex */
public final class c implements c0.c, y.a, q.b {

    /* renamed from: a  reason: collision with root package name */
    public final Context f260a;

    /* renamed from: b  reason: collision with root package name */
    public final int f261b;

    /* renamed from: c  reason: collision with root package name */
    public final String f262c;

    /* renamed from: d  reason: collision with root package name */
    public final d f263d;
    public final c0.d e;

    /* renamed from: h  reason: collision with root package name */
    public PowerManager.WakeLock f266h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f267i = false;

    /* renamed from: g  reason: collision with root package name */
    public int f265g = 0;

    /* renamed from: f  reason: collision with root package name */
    public final Object f264f = new Object();

    static {
        h.b("DelayMetCommandHandler");
    }

    public c(Context context, int i6, String str, d dVar) {
        this.f260a = context;
        this.f261b = i6;
        this.f263d = dVar;
        this.f262c = str;
        this.e = new c0.d(context, dVar.f270b, this);
    }

    @Override // y.a
    public final void a(String str, boolean z5) {
        h a6 = h.a();
        String.format("onExecuted %s, %s", str, Boolean.valueOf(z5));
        a6.getClass();
        d();
        if (z5) {
            Intent c6 = a.c(this.f260a, this.f262c);
            d dVar = this.f263d;
            dVar.e(new d.b(this.f261b, c6, dVar));
        }
        if (this.f267i) {
            Intent intent = new Intent(this.f260a, SystemAlarmService.class);
            intent.setAction("ACTION_CONSTRAINTS_CHANGED");
            d dVar2 = this.f263d;
            dVar2.e(new d.b(this.f261b, intent, dVar2));
        }
    }

    @Override // h0.q.b
    public final void b(String str) {
        h a6 = h.a();
        String.format("Exceeded time limits on execution for %s", str);
        a6.getClass();
        g();
    }

    @Override // c0.c
    public final void c(ArrayList arrayList) {
        g();
    }

    public final void d() {
        synchronized (this.f264f) {
            this.e.c();
            this.f263d.f271c.b(this.f262c);
            PowerManager.WakeLock wakeLock = this.f266h;
            if (wakeLock != null && wakeLock.isHeld()) {
                h a6 = h.a();
                String.format("Releasing wakelock %s for WorkSpec %s", this.f266h, this.f262c);
                a6.getClass();
                this.f266h.release();
            }
        }
    }

    @Override // c0.c
    public final void e(List<String> list) {
        if (!list.contains(this.f262c)) {
            return;
        }
        synchronized (this.f264f) {
            if (this.f265g == 0) {
                this.f265g = 1;
                h a6 = h.a();
                String.format("onAllConstraintsMet for %s", this.f262c);
                a6.getClass();
                if (this.f263d.f272d.f(this.f262c, null)) {
                    this.f263d.f271c.a(this.f262c, this);
                } else {
                    d();
                }
            } else {
                h a7 = h.a();
                String.format("Already started work for %s", this.f262c);
                a7.getClass();
            }
        }
    }

    public final void f() {
        this.f266h = l.a(this.f260a, String.format("%s (%s)", this.f262c, Integer.valueOf(this.f261b)));
        h a6 = h.a();
        String.format("Acquiring wakelock %s for WorkSpec %s", this.f266h, this.f262c);
        a6.getClass();
        this.f266h.acquire();
        o h6 = ((g0.q) this.f263d.e.f4716c.n()).h(this.f262c);
        if (h6 == null) {
            g();
            return;
        }
        boolean b6 = h6.b();
        this.f267i = b6;
        if (!b6) {
            h a7 = h.a();
            String.format("No constraints for %s", this.f262c);
            a7.getClass();
            e(Collections.singletonList(this.f262c));
            return;
        }
        this.e.b(Collections.singletonList(h6));
    }

    public final void g() {
        synchronized (this.f264f) {
            if (this.f265g < 2) {
                this.f265g = 2;
                h a6 = h.a();
                String.format("Stopping work for WorkSpec %s", this.f262c);
                a6.getClass();
                Context context = this.f260a;
                String str = this.f262c;
                Intent intent = new Intent(context, SystemAlarmService.class);
                intent.setAction("ACTION_STOP_WORK");
                intent.putExtra("KEY_WORKSPEC_ID", str);
                d dVar = this.f263d;
                dVar.e(new d.b(this.f261b, intent, dVar));
                if (this.f263d.f272d.d(this.f262c)) {
                    h a7 = h.a();
                    String.format("WorkSpec %s needs to be rescheduled", this.f262c);
                    a7.getClass();
                    Intent c6 = a.c(this.f260a, this.f262c);
                    d dVar2 = this.f263d;
                    dVar2.e(new d.b(this.f261b, c6, dVar2));
                } else {
                    h a8 = h.a();
                    String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.f262c);
                    a8.getClass();
                }
            } else {
                h a9 = h.a();
                String.format("Already stopped work for %s", this.f262c);
                a9.getClass();
            }
        }
    }
}
