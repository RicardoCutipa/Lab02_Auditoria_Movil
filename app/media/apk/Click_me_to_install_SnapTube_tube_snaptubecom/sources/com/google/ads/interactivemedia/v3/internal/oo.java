package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class oo implements mt {
    private final bs a;
    private long[] c;
    private boolean d;
    private yu e;
    private boolean f;
    private int g;
    private final jx b = new jx();
    private long h = C.TIME_UNSET;

    public oo(yu yuVar, bs bsVar, boolean z) {
        this.a = bsVar;
        this.e = yuVar;
        this.c = yuVar.b;
        a(yuVar, z);
    }

    public final String a() {
        return this.e.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final int a_(long j) {
        int max = Math.max(this.g, vf.b(this.c, j, true, false));
        int i = max - this.g;
        this.g = max;
        return i;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final boolean b() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final void c() throws IOException {
    }

    public final void a(yu yuVar, boolean z) {
        int i = this.g;
        long j = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = yuVar;
        long[] jArr = yuVar.b;
        this.c = jArr;
        long j2 = this.h;
        if (j2 != C.TIME_UNSET) {
            b(j2);
        } else if (j != C.TIME_UNSET) {
            this.g = vf.b(jArr, j, false, false);
        }
    }

    public final void b(long j) {
        int b = vf.b(this.c, j, true, false);
        this.g = b;
        if (!this.d || b != this.c.length) {
            j = C.TIME_UNSET;
        }
        this.h = j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final int a(bu buVar, ex exVar, boolean z) {
        if (!z && this.f) {
            int i = this.g;
            if (i == this.c.length) {
                if (this.d) {
                    return -3;
                }
                exVar.a(4);
                return -4;
            }
            this.g = i + 1;
            byte[] a = this.b.a(this.e.a[i]);
            if (a != null) {
                exVar.d(a.length);
                exVar.a(1);
                exVar.b.put(a);
                exVar.c = this.c[i];
                return -4;
            }
            return -3;
        }
        buVar.a = this.a;
        this.f = true;
        return -5;
    }
}
