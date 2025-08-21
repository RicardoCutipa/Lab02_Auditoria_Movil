package com.wandoujia.mtdownload;

import android.os.Handler;
import com.wandoujia.mtdownload.impl.StopRequestException;
import java.util.Map;
import o.lb4;
/* loaded from: classes4.dex */
public abstract class d {
    public final long a;
    public final Handler b;
    public String c;
    public final String d;
    public final long e;
    public long f;
    public String g;
    public lb4 h;
    public e i;
    public long j;
    public Map k;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ e a;

        public a(e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.i = this.a;
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public final /* synthetic */ long a;

        public b(long j) {
            this.a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.this.i != null) {
                e eVar = d.this.i;
                d dVar = d.this;
                eVar.h(dVar, dVar.e, this.a);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.this.i != null) {
                d.this.i.i(d.this);
            }
        }
    }

    /* renamed from: com.wandoujia.mtdownload.d$d  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class RunnableC0485d implements Runnable {
        public final /* synthetic */ StopRequestException a;

        public RunnableC0485d(StopRequestException stopRequestException) {
            this.a = stopRequestException;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.this.i != null) {
                d.this.i.e(d.this, this.a);
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface e {
        void e(d dVar, StopRequestException stopRequestException);

        void f(d dVar, long j);

        void h(d dVar, long j, long j2);

        void i(d dVar);
    }

    public d(long j, Handler handler, String str, String str2, long j2, long j3) {
        this.a = j;
        this.b = handler;
        this.c = str;
        this.d = str2;
        this.e = j2;
        this.f = j3;
        if (j2 > 0 && j3 <= 0) {
            throw new RuntimeException("Invalid argument");
        }
    }

    public void A() {
        w(null);
        s();
    }

    public synchronized long d() {
        return this.j;
    }

    public synchronized String e() {
        return this.g;
    }

    public Map f() {
        return this.k;
    }

    public synchronized long g() {
        return this.f;
    }

    public long h() {
        return this.a;
    }

    public long i() {
        return this.e;
    }

    public abstract boolean j();

    public void k() {
        q();
    }

    public final /* synthetic */ void l(long j) {
        e eVar = this.i;
        if (eVar != null) {
            eVar.f(this, j);
        }
    }

    public void m(StopRequestException stopRequestException) {
        this.b.post(new RunnableC0485d(stopRequestException));
    }

    public void n() {
        this.b.post(new c());
    }

    public void o(long j) {
        synchronized (this) {
            this.j = j;
        }
        this.b.post(new b(j));
    }

    public void p(final long j) {
        this.b.post(new Runnable() { // from class: o.z59
            @Override // java.lang.Runnable
            public final void run() {
                com.wandoujia.mtdownload.d.this.l(j);
            }
        });
    }

    public abstract void q();

    public abstract void r();

    public abstract void s();

    public synchronized void t(String str) {
        this.g = str;
    }

    public String toString() {
        return "Worker{seq=" + this.a + ", start=" + this.e + ", length=" + this.f + ", currentLength=" + this.j + '}';
    }

    public void u(Map map) {
        this.k = map;
    }

    public synchronized void v(long j) {
        this.f = j;
    }

    public void w(e eVar) {
        this.b.post(new a(eVar));
    }

    public void x(lb4 lb4Var) {
        this.h = lb4Var;
    }

    public synchronized void y(long j) {
        long j2 = this.e;
        if (j <= this.f + j2) {
            v(j - j2);
        } else {
            throw new RuntimeException("Invalid end: " + j + " > " + (this.e + this.f));
        }
    }

    public void z() {
        r();
    }
}
