package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.m;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import o.cg;
import o.dg;
import o.em5;
import o.i81;
import o.mb2;
import o.x68;
/* loaded from: classes2.dex */
public class l {
    public final dg a;
    public final int b;
    public final em5 c;
    public a d;
    public a e;
    public a f;
    public long g;

    /* loaded from: classes2.dex */
    public static final class a {
        public final long a;
        public final long b;
        public boolean c;
        public cg d;
        public a e;

        public a(long j, int i) {
            this.a = j;
            this.b = j + i;
        }

        public a a() {
            this.d = null;
            a aVar = this.e;
            this.e = null;
            return aVar;
        }

        public void b(cg cgVar, a aVar) {
            this.d = cgVar;
            this.e = aVar;
            this.c = true;
        }

        public int c(long j) {
            return ((int) (j - this.a)) + this.d.b;
        }
    }

    public l(dg dgVar) {
        this.a = dgVar;
        int individualAllocationLength = dgVar.getIndividualAllocationLength();
        this.b = individualAllocationLength;
        this.c = new em5(32);
        a aVar = new a(0L, individualAllocationLength);
        this.d = aVar;
        this.e = aVar;
        this.f = aVar;
    }

    public final void a(long j) {
        while (true) {
            a aVar = this.e;
            if (j >= aVar.b) {
                this.e = aVar.e;
            } else {
                return;
            }
        }
    }

    public final void b(a aVar) {
        if (!aVar.c) {
            return;
        }
        a aVar2 = this.f;
        int i = (aVar2.c ? 1 : 0) + (((int) (aVar2.a - aVar.a)) / this.b);
        cg[] cgVarArr = new cg[i];
        for (int i2 = 0; i2 < i; i2++) {
            cgVarArr[i2] = aVar.d;
            aVar = aVar.a();
        }
        this.a.b(cgVarArr);
    }

    public void c(long j) {
        a aVar;
        if (j == -1) {
            return;
        }
        while (true) {
            aVar = this.d;
            if (j < aVar.b) {
                break;
            }
            this.a.a(aVar.d);
            this.d = this.d.a();
        }
        if (this.e.a < aVar.a) {
            this.e = aVar;
        }
    }

    public void d(long j) {
        this.g = j;
        if (j != 0) {
            a aVar = this.d;
            if (j != aVar.a) {
                while (this.g > aVar.b) {
                    aVar = aVar.e;
                }
                a aVar2 = aVar.e;
                b(aVar2);
                a aVar3 = new a(aVar.b, this.b);
                aVar.e = aVar3;
                if (this.g == aVar.b) {
                    aVar = aVar3;
                }
                this.f = aVar;
                if (this.e == aVar2) {
                    this.e = aVar3;
                    return;
                }
                return;
            }
        }
        b(this.d);
        a aVar4 = new a(this.g, this.b);
        this.d = aVar4;
        this.e = aVar4;
        this.f = aVar4;
    }

    public long e() {
        return this.g;
    }

    public final void f(int i) {
        long j = this.g + i;
        this.g = j;
        a aVar = this.f;
        if (j == aVar.b) {
            this.f = aVar.e;
        }
    }

    public final int g(int i) {
        a aVar = this.f;
        if (!aVar.c) {
            aVar.b(this.a.allocate(), new a(this.f.b, this.b));
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }

    public final void h(long j, ByteBuffer byteBuffer, int i) {
        a(j);
        while (i > 0) {
            int min = Math.min(i, (int) (this.e.b - j));
            a aVar = this.e;
            byteBuffer.put(aVar.d.a, aVar.c(j), min);
            i -= min;
            j += min;
            a aVar2 = this.e;
            if (j == aVar2.b) {
                this.e = aVar2.e;
            }
        }
    }

    public final void i(long j, byte[] bArr, int i) {
        a(j);
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (this.e.b - j));
            a aVar = this.e;
            System.arraycopy(aVar.d.a, aVar.c(j), bArr, i - i2, min);
            i2 -= min;
            j += min;
            a aVar2 = this.e;
            if (j == aVar2.b) {
                this.e = aVar2.e;
            }
        }
    }

    public final void j(DecoderInputBuffer decoderInputBuffer, m.a aVar) {
        boolean z;
        int i;
        long j = aVar.b;
        this.c.I(1);
        i(j, this.c.a, 1);
        long j2 = j + 1;
        byte b = this.c.a[0];
        if ((b & 128) != 0) {
            z = true;
        } else {
            z = false;
        }
        int i2 = b & Byte.MAX_VALUE;
        i81 i81Var = decoderInputBuffer.b;
        byte[] bArr = i81Var.a;
        if (bArr == null) {
            i81Var.a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        i(j2, i81Var.a, i2);
        long j3 = j2 + i2;
        if (z) {
            this.c.I(2);
            i(j3, this.c.a, 2);
            j3 += 2;
            i = this.c.F();
        } else {
            i = 1;
        }
        int[] iArr = i81Var.d;
        if (iArr == null || iArr.length < i) {
            iArr = new int[i];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = i81Var.e;
        if (iArr3 == null || iArr3.length < i) {
            iArr3 = new int[i];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i * 6;
            this.c.I(i3);
            i(j3, this.c.a, i3);
            j3 += i3;
            this.c.M(0);
            for (int i4 = 0; i4 < i; i4++) {
                iArr2[i4] = this.c.F();
                iArr4[i4] = this.c.D();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = aVar.a - ((int) (j3 - aVar.b));
        }
        x68.a aVar2 = aVar.c;
        i81Var.b(i, iArr2, iArr4, aVar2.b, i81Var.a, aVar2.a, aVar2.c, aVar2.d);
        long j4 = aVar.b;
        int i5 = (int) (j3 - j4);
        aVar.b = j4 + i5;
        aVar.a -= i5;
    }

    public void k(DecoderInputBuffer decoderInputBuffer, m.a aVar) {
        if (decoderInputBuffer.n()) {
            j(decoderInputBuffer, aVar);
        }
        if (decoderInputBuffer.f()) {
            this.c.I(4);
            i(aVar.b, this.c.a, 4);
            int D = this.c.D();
            aVar.b += 4;
            aVar.a -= 4;
            decoderInputBuffer.l(D);
            h(aVar.b, decoderInputBuffer.c, D);
            aVar.b += D;
            int i = aVar.a - D;
            aVar.a = i;
            decoderInputBuffer.q(i);
            h(aVar.b, decoderInputBuffer.f, aVar.a);
            return;
        }
        decoderInputBuffer.l(aVar.a);
        h(aVar.b, decoderInputBuffer.c, aVar.a);
    }

    public void l() {
        b(this.d);
        a aVar = new a(0L, this.b);
        this.d = aVar;
        this.e = aVar;
        this.f = aVar;
        this.g = 0L;
        this.a.trim();
    }

    public void m() {
        this.e = this.d;
    }

    public int n(mb2 mb2Var, int i, boolean z) {
        int g = g(i);
        a aVar = this.f;
        int read = mb2Var.read(aVar.d.a, aVar.c(this.g), g);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        f(read);
        return read;
    }

    public void o(em5 em5Var, int i) {
        while (i > 0) {
            int g = g(i);
            a aVar = this.f;
            em5Var.h(aVar.d.a, aVar.c(this.g), g);
            i -= g;
            f(g);
        }
    }
}
