package com.google.ads.interactivemedia.v3.internal;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ay extends aq implements cd {
    private final sb b;
    private final rz c;
    private final Handler d;
    private final bk e;
    private final Handler f;
    private final CopyOnWriteArrayList<ar> g;
    private final cs h;
    private final ArrayDeque<Runnable> i;
    private boolean j;
    private boolean k;
    private int l;
    private boolean m;
    private int n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f131o;
    private boolean p;
    private cc q;
    private cb r;
    private int s;
    private int t;
    private long u;

    @SuppressLint({"HandlerLeak"})
    public ay(ci[] ciVarArr, rz rzVar, bw bwVar, sh shVar, ua uaVar, Looper looper) {
        boolean z;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = vf.e;
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 29 + String.valueOf(str).length());
        sb.append("Init ");
        sb.append(hexString);
        sb.append(" [ExoPlayerLib/2.9.6");
        sb.append("] [");
        sb.append(str);
        sb.append("]");
        Log.i("ExoPlayerImpl", sb.toString());
        if (ciVarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        qi.c(z);
        qi.a(ciVarArr);
        this.c = (rz) qi.a(rzVar);
        this.j = false;
        this.l = 0;
        this.m = false;
        this.g = new CopyOnWriteArrayList<>();
        sb sbVar = new sb(new ck[ciVarArr.length], new rt[ciVarArr.length], null);
        this.b = sbVar;
        this.h = new cs();
        this.q = cc.a;
        bc bcVar = new bc(this, looper);
        this.d = bcVar;
        this.r = cb.a(0L, sbVar);
        this.i = new ArrayDeque<>();
        bk bkVar = new bk(ciVarArr, rzVar, sbVar, bwVar, shVar, this.j, 0, false, bcVar, uaVar);
        this.e = bkVar;
        this.f = new Handler(bkVar.b());
    }

    private final boolean m() {
        if (!n() && this.r.c.a()) {
            return true;
        }
        return false;
    }

    private final boolean n() {
        if (!this.r.a.a() && this.n <= 0) {
            return false;
        }
        return true;
    }

    public final Looper a() {
        return this.d.getLooper();
    }

    public final void b(cf cfVar) {
        Iterator<ar> it2 = this.g.iterator();
        while (it2.hasNext()) {
            ar next = it2.next();
            if (next.a.equals(cfVar)) {
                next.a();
                this.g.remove(next);
            }
        }
    }

    public final boolean c() {
        return this.j;
    }

    public final void d() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = vf.e;
        String a = br.a();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 35 + String.valueOf(str).length() + String.valueOf(a).length());
        sb.append("Release ");
        sb.append(hexString);
        sb.append(" [ExoPlayerLib/2.9.6");
        sb.append("] [");
        sb.append(str);
        sb.append("] [");
        sb.append(a);
        sb.append("]");
        Log.i("ExoPlayerImpl", sb.toString());
        this.e.a();
        this.d.removeCallbacksAndMessages(null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final int e() {
        if (n()) {
            return this.s;
        }
        cb cbVar = this.r;
        return cbVar.a.a(cbVar.c.a, this.h).b;
    }

    public final long f() {
        if (m()) {
            cb cbVar = this.r;
            lo loVar = cbVar.c;
            cbVar.a.a(loVar.a, this.h);
            return at.a(this.h.c(loVar.b, loVar.c));
        }
        cq l = l();
        if (l.a()) {
            return C.TIME_UNSET;
        }
        return at.a(l.a(e(), this.a, false, 0L).e);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final long g() {
        if (n()) {
            return this.u;
        }
        if (this.r.c.a()) {
            return at.a(this.r.m);
        }
        cb cbVar = this.r;
        lo loVar = cbVar.c;
        long a = at.a(cbVar.m);
        this.r.a.a(loVar.a, this.h);
        return a + this.h.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final long h() {
        return Math.max(0L, at.a(this.r.l));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final int i() {
        if (m()) {
            return this.r.c.b;
        }
        return -1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final int j() {
        if (m()) {
            return this.r.c.c;
        }
        return -1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final long k() {
        if (m()) {
            cb cbVar = this.r;
            cbVar.a.a(cbVar.c.a, this.h);
            return this.h.a() + at.a(this.r.e);
        }
        return g();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final cq l() {
        return this.r.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(CopyOnWriteArrayList<ar> copyOnWriteArrayList, as asVar) {
        Iterator<ar> it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            it2.next().a(asVar);
        }
    }

    public final void a(cf cfVar) {
        this.g.addIfAbsent(new ar(cfVar));
    }

    public final void a(ln lnVar, boolean z, boolean z2) {
        cb a = a(z, z2, 2);
        this.f131o = true;
        this.n++;
        this.e.a(lnVar, z, z2);
        a(a, false, 4, 1, false);
    }

    public final int b() {
        return this.r.f;
    }

    public final void a(boolean z, boolean z2) {
        boolean z3 = z && !z2;
        if (this.k != z3) {
            this.k = z3;
            this.e.a(z3);
        }
        if (this.j != z) {
            this.j = z;
            a(new bm(z, this.r.f));
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final void a(int i, long j) {
        long b;
        cq cqVar = this.r.a;
        if (i >= 0 && (cqVar.a() || i < cqVar.b())) {
            this.p = true;
            this.n++;
            if (m()) {
                Log.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                this.d.obtainMessage(0, 1, -1, this.r).sendToTarget();
                return;
            }
            this.s = i;
            if (cqVar.a()) {
                this.u = j == C.TIME_UNSET ? 0L : j;
                this.t = 0;
            } else {
                if (j == C.TIME_UNSET) {
                    b = cqVar.a(i, this.a, false, 0L).d;
                } else {
                    b = at.b(j);
                }
                long j2 = b;
                Pair<Object, Long> a = cqVar.a(this.a, this.h, i, j2);
                this.u = at.a(j2);
                this.t = cqVar.a(a.first);
            }
            this.e.a(cqVar, i, at.b(j));
            a(az.a);
            return;
        }
        throw new bv(cqVar, i, j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final void a(boolean z) {
        cb a = a(z, z, 1);
        this.n++;
        this.e.b(z);
        a(a, false, 4, 1, false);
    }

    public final cg a(ci ciVar) {
        return new cg(this.e, ciVar, this.r.a, e(), this.f);
    }

    public final void a(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    final aw awVar = (aw) message.obj;
                    a(new as(awVar) { // from class: com.google.ads.interactivemedia.v3.internal.ba
                        private final aw a;

                        {
                            this.a = awVar;
                        }

                        @Override // com.google.ads.interactivemedia.v3.internal.as
                        public final void a(cf cfVar) {
                            cfVar.a(this.a);
                        }
                    });
                    return;
                }
                throw new IllegalStateException();
            }
            cc ccVar = (cc) message.obj;
            if (this.q.equals(ccVar)) {
                return;
            }
            this.q = ccVar;
            a(new co(ccVar));
            return;
        }
        cb cbVar = (cb) message.obj;
        int i2 = message.arg1;
        int i3 = message.arg2;
        boolean z = i3 != -1;
        int i4 = this.n - i2;
        this.n = i4;
        if (i4 == 0) {
            if (cbVar.d == C.TIME_UNSET) {
                cbVar = cbVar.a(cbVar.c, 0L, cbVar.e);
            }
            cb cbVar2 = cbVar;
            if ((!this.r.a.a() || this.f131o) && cbVar2.a.a()) {
                this.t = 0;
                this.s = 0;
                this.u = 0L;
            }
            int i5 = this.f131o ? 0 : 2;
            boolean z2 = this.p;
            this.f131o = false;
            this.p = false;
            a(cbVar2, z, i3, i5, z2);
        }
    }

    private final cb a(boolean z, boolean z2, int i) {
        int a;
        lo loVar;
        if (z) {
            this.s = 0;
            this.t = 0;
            this.u = 0L;
        } else {
            this.s = e();
            if (n()) {
                a = this.t;
            } else {
                cb cbVar = this.r;
                a = cbVar.a.a(cbVar.c.a);
            }
            this.t = a;
            this.u = g();
        }
        boolean z3 = z || z2;
        if (z3) {
            loVar = this.r.a(false, this.a);
        } else {
            loVar = this.r.c;
        }
        lo loVar2 = loVar;
        long j = z3 ? 0L : this.r.m;
        return new cb(z2 ? cq.a : this.r.a, z2 ? null : this.r.b, loVar2, j, z3 ? C.TIME_UNSET : this.r.e, i, false, z2 ? mz.a : this.r.h, z2 ? this.b : this.r.i, loVar2, j, 0L, j);
    }

    private final void a(cb cbVar, boolean z, int i, int i2, boolean z2) {
        cb cbVar2 = this.r;
        this.r = cbVar;
        a(new bd(cbVar, cbVar2, this.g, this.c, z, i, i2, z2, this.j));
    }

    private final void a(final as asVar) {
        final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.g);
        a(new Runnable(copyOnWriteArrayList, asVar) { // from class: com.google.ads.interactivemedia.v3.internal.bb
            private final CopyOnWriteArrayList a;
            private final as b;

            {
                this.a = copyOnWriteArrayList;
                this.b = asVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ay.c(this.a, this.b);
            }
        });
    }

    private final void a(Runnable runnable) {
        boolean z = !this.i.isEmpty();
        this.i.addLast(runnable);
        if (z) {
            return;
        }
        while (!this.i.isEmpty()) {
            this.i.peekFirst().run();
            this.i.removeFirst();
        }
    }
}
