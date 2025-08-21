package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import o.em5;
import o.kz;
import o.l05;
import o.x68;
/* loaded from: classes2.dex */
public final class b extends TagPayloadReader {
    public final em5 b;
    public final em5 c;
    public int d;
    public boolean e;
    public boolean f;
    public int g;

    public b(x68 x68Var) {
        super(x68Var);
        this.b = new em5(l05.a);
        this.c = new em5(4);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean b(em5 em5Var) {
        int z = em5Var.z();
        int i = (z >> 4) & 15;
        int i2 = z & 15;
        if (i2 == 7) {
            this.g = i;
            if (i != 5) {
                return true;
            }
            return false;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i2);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean c(em5 em5Var, long j) {
        int i;
        int z = em5Var.z();
        long l = j + (em5Var.l() * 1000);
        if (z == 0 && !this.e) {
            em5 em5Var2 = new em5(new byte[em5Var.a()]);
            em5Var.h(em5Var2.a, 0, em5Var.a());
            kz b = kz.b(em5Var2);
            this.d = b.b;
            this.a.c(Format.N(null, MimeTypes.VIDEO_H264, null, -1, -1, b.c, b.d, -1.0f, b.a, -1, b.e, null));
            this.e = true;
            return false;
        } else if (z != 1 || !this.e) {
            return false;
        } else {
            if (this.g == 1) {
                i = 1;
            } else {
                i = 0;
            }
            if (!this.f && i == 0) {
                return false;
            }
            byte[] bArr = this.c.a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i2 = 4 - this.d;
            int i3 = 0;
            while (em5Var.a() > 0) {
                em5Var.h(this.c.a, i2, this.d);
                this.c.M(0);
                int D = this.c.D();
                this.b.M(0);
                this.a.d(this.b, 4);
                this.a.d(em5Var, D);
                i3 = i3 + 4 + D;
            }
            this.a.a(l, i, i3, 0, null);
            this.f = true;
            return true;
        }
    }
}
