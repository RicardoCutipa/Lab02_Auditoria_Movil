package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Arrays;
/* loaded from: classes2.dex */
public abstract class nq extends ng {
    private byte[] a;
    private volatile boolean b;

    public nq(sn snVar, sr srVar, int i, bs bsVar, int i2, Object obj, byte[] bArr) {
        super(snVar, srVar, 3, bsVar, i2, obj, C.TIME_UNSET, C.TIME_UNSET);
        this.a = bArr;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.to
    public final void a() {
        this.b = true;
    }

    public abstract void a(byte[] bArr, int i) throws IOException;

    @Override // com.google.ads.interactivemedia.v3.internal.to
    public final void b() throws IOException, InterruptedException {
        try {
            this.j.a(this.c);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.b) {
                byte[] bArr = this.a;
                if (bArr == null) {
                    this.a = new byte[16384];
                } else if (bArr.length < i2 + 16384) {
                    this.a = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i = this.j.a(this.a, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.b) {
                a(this.a, i2);
            }
            vf.a((sn) this.j);
        } catch (Throwable th) {
            vf.a((sn) this.j);
            throw th;
        }
    }

    public final byte[] c() {
        return this.a;
    }
}
