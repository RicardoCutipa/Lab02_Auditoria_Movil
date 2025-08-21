package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import com.google.ads.interactivemedia.v3.internal.js;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class pw extends ns {
    private static final AtomicInteger b = new AtomicInteger();
    private final boolean A;
    private fq B;
    private boolean C;
    private qa D;
    private int E;
    private boolean F;
    private volatile boolean G;
    private boolean H;
    public final int a;
    private final int l;
    private final qo m;
    private final sn n;

    /* renamed from: o  reason: collision with root package name */
    private final sr f166o;
    private final boolean p;
    private final boolean q;
    private final ve r;
    private final boolean s;
    private final pt t;
    private final List<bs> u;
    private final fa v;
    private final fq w;
    private final km x;
    private final ut y;
    private final boolean z;

    private pw(pt ptVar, sn snVar, sr srVar, boolean z, sn snVar2, sr srVar2, boolean z2, qo qoVar, List<bs> list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, boolean z4, ve veVar, fa faVar, fq fqVar, km kmVar, ut utVar, boolean z5) {
        super(snVar, srVar, qoVar.b, i, obj, j, j2, j3);
        this.z = z;
        this.l = i2;
        this.n = snVar2;
        this.f166o = srVar2;
        this.A = z2;
        this.m = qoVar;
        this.p = z4;
        this.r = veVar;
        this.q = z3;
        this.t = ptVar;
        this.u = list;
        this.v = faVar;
        this.w = fqVar;
        this.x = kmVar;
        this.y = utVar;
        this.s = z5;
        this.F = srVar2 != null;
        this.a = b.getAndIncrement();
    }

    public static pw a(pt ptVar, sn snVar, long j, qp qpVar, int i, qo qoVar, List<bs> list, int i2, Object obj, boolean z, qg qgVar, pw pwVar, byte[] bArr, byte[] bArr2) {
        boolean z2;
        boolean z3;
        sn snVar2;
        sr srVar;
        km kmVar;
        ut utVar;
        fq fqVar;
        boolean z4;
        qq qqVar = qpVar.l.get(i);
        sr srVar2 = new sr(qi.a(qpVar.n, qqVar.a), qqVar.i, qqVar.j, null);
        boolean z5 = bArr != null;
        sn a = a(snVar, bArr, z5 ? a(qqVar.h) : null);
        qq qqVar2 = qqVar.b;
        if (qqVar2 != null) {
            boolean z6 = bArr2 != null;
            byte[] a2 = z6 ? a(qqVar2.h) : null;
            z2 = z5;
            sr srVar3 = new sr(qi.a(qpVar.n, qqVar2.a), qqVar2.i, qqVar2.j, null);
            sn a3 = a(snVar, bArr2, a2);
            srVar = srVar3;
            boolean z7 = z6;
            snVar2 = a3;
            z3 = z7;
        } else {
            z2 = z5;
            z3 = false;
            snVar2 = null;
            srVar = null;
        }
        long j2 = j + qqVar.e;
        long j3 = j2 + qqVar.c;
        int i3 = qpVar.e + qqVar.d;
        if (pwVar != null) {
            km kmVar2 = pwVar.x;
            ut utVar2 = pwVar.y;
            boolean z8 = (pwVar.m == qoVar && pwVar.H) ? false : true;
            kmVar = kmVar2;
            utVar = utVar2;
            fqVar = (pwVar.C && pwVar.l == i3 && !z8) ? pwVar.B : null;
            z4 = z8;
        } else {
            kmVar = new km();
            utVar = new ut(10);
            fqVar = null;
            z4 = false;
        }
        return new pw(ptVar, a, srVar2, z2, snVar2, srVar, z3, qoVar, list, i2, obj, j2, j3, qpVar.f + i, i3, qqVar.k, z, qgVar.a(i3), qqVar.f, fqVar, kmVar, utVar, z4);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.to
    public final void b() throws IOException, InterruptedException {
        fq fqVar;
        if (this.B == null && (fqVar = this.w) != null) {
            this.B = fqVar;
            this.C = true;
            this.F = false;
            this.D.a(this.a, this.s, true);
        }
        if (this.F) {
            a(this.n, this.f166o, this.A);
            this.E = 0;
            this.F = false;
        }
        if (!this.G) {
            if (!this.q) {
                if (!this.p) {
                    this.r.e();
                } else if (this.r.a() == Long.MAX_VALUE) {
                    this.r.a(this.h);
                }
                a(this.j, this.c, this.z);
            }
            this.H = true;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ns
    public final boolean h() {
        return this.H;
    }

    public final void a(qa qaVar) {
        this.D = qaVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.to
    public final void a() {
        this.G = true;
    }

    private final void a(sn snVar, sr srVar, boolean z) throws IOException, InterruptedException {
        sr a;
        sn snVar2;
        boolean z2;
        fr frVar;
        long j;
        int i = 0;
        if (z) {
            snVar2 = snVar;
            z2 = this.E != 0;
            a = srVar;
        } else {
            a = srVar.a(this.E);
            snVar2 = snVar;
            z2 = false;
        }
        try {
            fr frVar2 = new fr(snVar, a.d, snVar2.a(a));
            if (this.B == null) {
                long a2 = a(frVar2);
                frVar2.a();
                pt ptVar = this.t;
                fq fqVar = this.w;
                Uri uri = a.a;
                bs bsVar = this.e;
                List<bs> list = this.u;
                fa faVar = this.v;
                ve veVar = this.r;
                snVar.b();
                frVar = frVar2;
                pu a3 = ptVar.a(fqVar, uri, bsVar, list, faVar, veVar, frVar);
                this.B = a3.a;
                this.C = a3.c;
                if (a3.b) {
                    qa qaVar = this.D;
                    if (a2 != C.TIME_UNSET) {
                        j = this.r.b(a2);
                    } else {
                        j = this.h;
                    }
                    qaVar.b(j);
                }
                this.D.a(this.a, this.s, false);
                this.B.a(this.D);
            } else {
                frVar = frVar2;
            }
            if (z2) {
                frVar.b(this.E);
            }
            while (i == 0 && !this.G) {
                i = this.B.a(frVar, (fx) null);
            }
            this.E = (int) (frVar.c() - srVar.d);
            vf.a(snVar);
        } catch (Throwable th) {
            vf.a(snVar);
            throw th;
        }
    }

    private final long a(fr frVar) throws IOException, InterruptedException {
        frVar.a();
        try {
            frVar.c(this.y.a, 0, 10);
            this.y.a(10);
        } catch (EOFException unused) {
        }
        if (this.y.i() != km.a) {
            return C.TIME_UNSET;
        }
        this.y.d(3);
        int o2 = this.y.o();
        int i = o2 + 10;
        ut utVar = this.y;
        byte[] bArr = utVar.a;
        if (i > bArr.length) {
            utVar.a(i);
            System.arraycopy(bArr, 0, this.y.a, 0, 10);
        }
        frVar.c(this.y.a, 10, o2);
        js a = this.x.a(this.y.a, o2);
        if (a == null) {
            return C.TIME_UNSET;
        }
        int a2 = a.a();
        for (int i2 = 0; i2 < a2; i2++) {
            js.a a3 = a.a(i2);
            if (a3 instanceof ku) {
                ku kuVar = (ku) a3;
                if ("com.apple.streaming.transportStreamTimestamp".equals(kuVar.a)) {
                    System.arraycopy(kuVar.b, 0, this.y.a, 0, 8);
                    this.y.a(8);
                    return this.y.m() & 8589934591L;
                }
            }
        }
        return C.TIME_UNSET;
    }

    private static byte[] a(String str) {
        if (vf.d(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    private static sn a(sn snVar, byte[] bArr, byte[] bArr2) {
        return bArr != null ? new pk(snVar, bArr, bArr2) : snVar;
    }
}
