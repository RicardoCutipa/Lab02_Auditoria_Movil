package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import android.os.Handler;
import java.io.IOException;
/* loaded from: classes2.dex */
public class lk implements to {
    final /* synthetic */ me a;
    private final Uri b;
    private final ty c;
    private final mh d;
    private final fs e;
    private final uo f;
    private volatile boolean h;
    private long j;
    private gc m;
    private boolean n;
    private final fx g = new fx();
    private boolean i = true;
    private long l = -1;
    private sr k = a(0);

    public lk(me meVar, Uri uri, sn snVar, mh mhVar, fs fsVar, uo uoVar) {
        this.a = meVar;
        this.b = uri;
        this.c = new ty(snVar);
        this.d = mhVar;
        this.e = fsVar;
        this.f = uoVar;
    }

    public static /* synthetic */ long c(lk lkVar) {
        return lkVar.j;
    }

    public static /* synthetic */ long d(lk lkVar) {
        return lkVar.l;
    }

    public void a(ut utVar) {
        long r;
        long max;
        if (this.n) {
            r = this.a.r();
            max = Math.max(r, this.j);
        } else {
            max = this.j;
        }
        long j = max;
        int b = utVar.b();
        gc gcVar = (gc) qi.a(this.m);
        gcVar.a(utVar, b);
        gcVar.a(j, 1, b, 0, null);
        this.n = true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.to
    public void b() throws IOException, InterruptedException {
        jy jyVar;
        long j;
        Handler handler;
        Runnable runnable;
        jy jyVar2;
        jy jyVar3;
        bs bsVar;
        int i = 0;
        while (i == 0 && !this.h) {
            fr frVar = null;
            try {
                long j2 = this.g.a;
                sr a = a(j2);
                this.k = a;
                long a2 = this.c.a(a);
                this.l = a2;
                if (a2 != -1) {
                    this.l = a2 + j2;
                }
                Uri uri = (Uri) qi.a(this.c.a());
                this.a.r = jy.a(this.c.b());
                sn snVar = this.c;
                jyVar = this.a.r;
                if (jyVar != null) {
                    jyVar2 = this.a.r;
                    if (jyVar2.b != -1) {
                        ty tyVar = this.c;
                        jyVar3 = this.a.r;
                        snVar = new lj(tyVar, jyVar3.b, this);
                        gc i2 = this.a.i();
                        this.m = i2;
                        bsVar = me.a;
                        i2.a(bsVar);
                    }
                }
                fr frVar2 = new fr(snVar, j2, this.l);
                try {
                    fq a3 = this.d.a(frVar2, this.e, uri);
                    if (this.i) {
                        a3.a(j2, this.j);
                        this.i = false;
                    }
                    while (i == 0 && !this.h) {
                        this.f.c();
                        i = a3.a(frVar2, this.g);
                        long c = frVar2.c();
                        j = this.a.i;
                        if (c > j + j2) {
                            j2 = frVar2.c();
                            this.f.b();
                            handler = this.a.f157o;
                            runnable = this.a.n;
                            handler.post(runnable);
                        }
                    }
                    if (i == 1) {
                        i = 0;
                    } else {
                        this.g.a = frVar2.c();
                    }
                    vf.a((sn) this.c);
                } catch (Throwable th) {
                    th = th;
                    frVar = frVar2;
                    if (i != 1 && frVar != null) {
                        this.g.a = frVar.c();
                    }
                    vf.a((sn) this.c);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.to
    public void a() {
        this.h = true;
    }

    private sr a(long j) {
        String str;
        Uri uri = this.b;
        str = this.a.h;
        return new sr(uri, j, -1L, str, 22);
    }

    public void a(long j, long j2) {
        this.g.a = j;
        this.j = j2;
        this.i = true;
        this.n = false;
    }

    public static /* synthetic */ sr a(lk lkVar) {
        return lkVar.k;
    }

    public static /* synthetic */ void a(lk lkVar, long j, long j2) {
        lkVar.a(j, j2);
    }

    public static /* synthetic */ ty b(lk lkVar) {
        return lkVar.c;
    }
}
