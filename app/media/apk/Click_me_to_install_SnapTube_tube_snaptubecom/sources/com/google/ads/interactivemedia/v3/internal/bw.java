package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
/* loaded from: classes2.dex */
public class bw {
    private final sf a;
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final int f;
    private final boolean g;
    private final uw h;
    private final long i;
    private final boolean j;
    private int k;
    private boolean l;

    public bw() {
        this(new sf(true, 65536));
    }

    public void a() {
        a(false);
    }

    public void b() {
        a(true);
    }

    public void c() {
        a(true);
    }

    public sf d() {
        return this.a;
    }

    public long e() {
        return this.i;
    }

    public boolean f() {
        return this.j;
    }

    @Deprecated
    public bw(sf sfVar) {
        this(sfVar, DefaultLoadControl.DEFAULT_MIN_BUFFER_MS, DefaultLoadControl.DEFAULT_MAX_BUFFER_MS, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, 5000, -1, true);
    }

    public static int b(ci[] ciVarArr, rw rwVar) {
        int i = 0;
        for (int i2 = 0; i2 < ciVarArr.length; i2++) {
            if (rwVar.a(i2) != null) {
                i += vf.g(ciVarArr[i2].a());
            }
        }
        return i;
    }

    public void a(ci[] ciVarArr, rw rwVar) {
        int i = this.f;
        if (i == -1) {
            i = b(ciVarArr, rwVar);
        }
        this.k = i;
        this.a.a(i);
    }

    @Deprecated
    public bw(sf sfVar, int i, int i2, int i3, int i4, int i5, boolean z) {
        this(sfVar, DefaultLoadControl.DEFAULT_MIN_BUFFER_MS, DefaultLoadControl.DEFAULT_MAX_BUFFER_MS, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, 5000, -1, true, null);
    }

    @Deprecated
    public bw(sf sfVar, int i, int i2, int i3, int i4, int i5, boolean z, uw uwVar) {
        this(sfVar, i, i2, i3, i4, i5, z, null, 0, false);
    }

    public bw(sf sfVar, int i, int i2, int i3, int i4, int i5, boolean z, uw uwVar, int i6, boolean z2) {
        a(i3, 0, "bufferForPlaybackMs", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        a(i4, 0, "bufferForPlaybackAfterRebufferMs", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        a(i, i3, "minBufferMs", "bufferForPlaybackMs");
        a(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i2, i, "maxBufferMs", "minBufferMs");
        a(0, 0, "backBufferDurationMs", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.a = sfVar;
        this.b = at.b(i);
        this.c = at.b(i2);
        this.d = at.b(i3);
        this.e = at.b(i4);
        this.f = i5;
        this.g = z;
        this.h = uwVar;
        this.i = at.b(0L);
        this.j = false;
    }

    public boolean a(long j, float f) {
        boolean z;
        boolean z2 = true;
        boolean z3 = this.a.e() >= this.k;
        boolean z4 = this.l;
        long j2 = this.b;
        if (f > 1.0f) {
            j2 = Math.min(vf.a(j2, f), this.c);
        }
        if (j < j2) {
            if (!this.g && z3) {
                z2 = false;
            }
            this.l = z2;
        } else if (j >= this.c || z3) {
            this.l = false;
        }
        if (this.h == null || (z = this.l) == z4) {
            return this.l;
        }
        if (z) {
            throw new NoSuchMethodError();
        }
        throw new NoSuchMethodError();
    }

    public boolean a(long j, float f, boolean z) {
        long b = vf.b(j, f);
        long j2 = z ? this.e : this.d;
        if (j2 <= 0 || b >= j2) {
            return true;
        }
        return !this.g && this.a.e() >= this.k;
    }

    private void a(boolean z) {
        this.k = 0;
        if (this.h != null && this.l) {
            throw new NoSuchMethodError();
        }
        this.l = false;
        if (z) {
            this.a.d();
        }
    }

    private static void a(int i, int i2, String str, String str2) {
        boolean z = i >= i2;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(" cannot be less than ");
        sb.append(str2);
        qi.a(z, sb.toString());
    }
}
