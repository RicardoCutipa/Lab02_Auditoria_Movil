package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class hz implements ic {
    private static final byte[] a = {73, 68, 51};
    private final boolean b;
    private final us c;
    private final ut d;
    private final String e;
    private String f;
    private gc g;
    private gc h;
    private int i;
    private int j;
    private int k;
    private boolean l;
    private boolean m;
    private int n;

    /* renamed from: o  reason: collision with root package name */
    private int f149o;
    private int p;
    private boolean q;
    private long r;
    private int s;
    private long t;
    private gc u;
    private long v;

    public hz(boolean z) {
        this(true, null);
    }

    public static boolean a(int i) {
        return (i & 65526) == 65520;
    }

    private final void d() {
        this.m = false;
        e();
    }

    private final void e() {
        this.i = 0;
        this.j = 0;
        this.k = 256;
    }

    private final void f() {
        this.i = 3;
        this.j = 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void b() {
    }

    public final long c() {
        return this.r;
    }

    public hz(boolean z, String str) {
        this.c = new us(new byte[7]);
        this.d = new ut(Arrays.copyOf(a, 10));
        e();
        this.n = -1;
        this.f149o = -1;
        this.r = C.TIME_UNSET;
        this.b = z;
        this.e = str;
    }

    private static boolean b(ut utVar, byte[] bArr, int i) {
        if (utVar.b() < i) {
            return false;
        }
        utVar.a(bArr, 0, i);
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a() {
        d();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(fs fsVar, jd jdVar) {
        jdVar.a();
        this.f = jdVar.c();
        this.g = fsVar.a(jdVar.b(), 1);
        if (this.b) {
            jdVar.a();
            gc a2 = fsVar.a(jdVar.b(), 4);
            this.h = a2;
            a2.a(bs.a(jdVar.c(), MimeTypes.APPLICATION_ID3, (String) null, -1, (fa) null));
            return;
        }
        this.h = new fp();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(long j, int i) {
        this.t = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x028c, code lost:
        r23.c(r11);
     */
    @Override // com.google.ads.interactivemedia.v3.internal.ic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.google.ads.interactivemedia.v3.internal.ut r23) throws com.google.ads.interactivemedia.v3.internal.ca {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.hz.a(com.google.ads.interactivemedia.v3.internal.ut):void");
    }

    private final boolean a(ut utVar, byte[] bArr, int i) {
        int min = Math.min(utVar.b(), i - this.j);
        utVar.a(bArr, this.j, min);
        int i2 = this.j + min;
        this.j = i2;
        return i2 == i;
    }

    private final void a(gc gcVar, long j, int i, int i2) {
        this.i = 4;
        this.j = i;
        this.u = gcVar;
        this.v = j;
        this.s = i2;
    }

    private static boolean a(byte b, byte b2) {
        return a(((b & 255) << 8) | (b2 & 255));
    }
}
