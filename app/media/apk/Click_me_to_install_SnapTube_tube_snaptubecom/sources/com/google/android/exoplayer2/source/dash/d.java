package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.source.m;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import o.dg;
import o.em5;
import o.go0;
import o.h52;
import o.is4;
import o.mb1;
import o.mb2;
import o.ni8;
import o.nx1;
import o.x68;
import o.yp2;
/* loaded from: classes2.dex */
public final class d implements Handler.Callback {
    public final dg a;
    public final b b;
    public mb1 f;
    public long g;
    public boolean j;
    public boolean k;
    public final TreeMap e = new TreeMap();
    public final Handler d = ni8.w(this);
    public final h52 c = new h52();
    public long h = C.TIME_UNSET;
    public long i = C.TIME_UNSET;

    /* loaded from: classes2.dex */
    public static final class a {
        public final long a;
        public final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(long j);

        void b();
    }

    /* loaded from: classes2.dex */
    public final class c implements x68 {
        public final m a;
        public final yp2 b = new yp2();
        public final is4 c = new is4();

        public c(dg dgVar) {
            this.a = new m(dgVar, d.this.d.getLooper(), nx1.d());
        }

        @Override // o.x68
        public void a(long j, int i, int i2, int i3, x68.a aVar) {
            this.a.a(j, i, i2, i3, aVar);
            j();
        }

        @Override // o.x68
        public int b(mb2 mb2Var, int i, boolean z) {
            return this.a.b(mb2Var, i, z);
        }

        @Override // o.x68
        public void c(Format format) {
            this.a.c(format);
        }

        @Override // o.x68
        public void d(em5 em5Var, int i) {
            this.a.d(em5Var, i);
        }

        public final is4 e() {
            this.c.b();
            if (this.a.K(this.b, this.c, false, false, 0L) == -4) {
                this.c.m();
                return this.c;
            }
            return null;
        }

        public boolean f(long j) {
            return d.this.i(j);
        }

        public boolean g(go0 go0Var) {
            return d.this.j(go0Var);
        }

        public void h(go0 go0Var) {
            d.this.m(go0Var);
        }

        public final void i(long j, long j2) {
            d.this.d.sendMessage(d.this.d.obtainMessage(1, new a(j, j2)));
        }

        public final void j() {
            while (this.a.E(false)) {
                is4 e = e();
                if (e != null) {
                    long j = e.e;
                    EventMessage eventMessage = (EventMessage) d.this.c.a(e).c(0);
                    if (d.g(eventMessage.a, eventMessage.b)) {
                        k(j, eventMessage);
                    }
                }
            }
            this.a.o();
        }

        public final void k(long j, EventMessage eventMessage) {
            long e = d.e(eventMessage);
            if (e == C.TIME_UNSET) {
                return;
            }
            i(j, e);
        }

        public void l() {
            this.a.M();
        }
    }

    public d(mb1 mb1Var, b bVar, dg dgVar) {
        this.f = mb1Var;
        this.b = bVar;
        this.a = dgVar;
    }

    public static long e(EventMessage eventMessage) {
        try {
            return ni8.z0(ni8.B(eventMessage.e));
        } catch (ParserException unused) {
            return C.TIME_UNSET;
        }
    }

    public static boolean g(String str, String str2) {
        if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || MBridgeConstans.API_REUQEST_CATEGORY_APP.equals(str2) || "3".equals(str2))) {
            return true;
        }
        return false;
    }

    public final Map.Entry d(long j) {
        return this.e.ceilingEntry(Long.valueOf(j));
    }

    public final void f(long j, long j2) {
        Long l = (Long) this.e.get(Long.valueOf(j2));
        if (l == null) {
            this.e.put(Long.valueOf(j2), Long.valueOf(j));
        } else if (l.longValue() > j) {
            this.e.put(Long.valueOf(j2), Long.valueOf(j));
        }
    }

    public final void h() {
        long j = this.i;
        if (j != C.TIME_UNSET && j == this.h) {
            return;
        }
        this.j = true;
        this.i = this.h;
        this.b.b();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.k) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        f(aVar.a, aVar.b);
        return true;
    }

    public boolean i(long j) {
        mb1 mb1Var = this.f;
        boolean z = false;
        if (!mb1Var.d) {
            return false;
        }
        if (this.j) {
            return true;
        }
        Map.Entry d = d(mb1Var.h);
        if (d != null && ((Long) d.getValue()).longValue() < j) {
            this.g = ((Long) d.getKey()).longValue();
            l();
            z = true;
        }
        if (z) {
            h();
        }
        return z;
    }

    public boolean j(go0 go0Var) {
        if (!this.f.d) {
            return false;
        }
        if (this.j) {
            return true;
        }
        long j = this.h;
        if (j == C.TIME_UNSET || j >= go0Var.f) {
            return false;
        }
        h();
        return true;
    }

    public c k() {
        return new c(this.a);
    }

    public final void l() {
        this.b.a(this.g);
    }

    public void m(go0 go0Var) {
        long j = this.h;
        if (j != C.TIME_UNSET || go0Var.g > j) {
            this.h = go0Var.g;
        }
    }

    public void n() {
        this.k = true;
        this.d.removeCallbacksAndMessages(null);
    }

    public final void o() {
        Iterator it2 = this.e.entrySet().iterator();
        while (it2.hasNext()) {
            if (((Long) ((Map.Entry) it2.next()).getKey()).longValue() < this.f.h) {
                it2.remove();
            }
        }
    }

    public void p(mb1 mb1Var) {
        this.j = false;
        this.g = C.TIME_UNSET;
        this.f = mb1Var;
        o();
    }
}
