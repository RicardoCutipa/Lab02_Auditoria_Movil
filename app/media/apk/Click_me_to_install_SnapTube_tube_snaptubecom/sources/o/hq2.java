package o;

import com.google.android.exoplayer2.k;
/* loaded from: classes2.dex */
public abstract class hq2 extends com.google.android.exoplayer2.k {
    public final com.google.android.exoplayer2.k b;

    public hq2(com.google.android.exoplayer2.k kVar) {
        this.b = kVar;
    }

    @Override // com.google.android.exoplayer2.k
    public int a(boolean z) {
        return this.b.a(z);
    }

    @Override // com.google.android.exoplayer2.k
    public int b(Object obj) {
        return this.b.b(obj);
    }

    @Override // com.google.android.exoplayer2.k
    public int c(boolean z) {
        return this.b.c(z);
    }

    @Override // com.google.android.exoplayer2.k
    public int e(int i, int i2, boolean z) {
        return this.b.e(i, i2, z);
    }

    @Override // com.google.android.exoplayer2.k
    public int i() {
        return this.b.i();
    }

    @Override // com.google.android.exoplayer2.k
    public int l(int i, int i2, boolean z) {
        return this.b.l(i, i2, z);
    }

    @Override // com.google.android.exoplayer2.k
    public Object m(int i) {
        return this.b.m(i);
    }

    @Override // com.google.android.exoplayer2.k
    public k.c o(int i, k.c cVar, long j) {
        return this.b.o(i, cVar, j);
    }

    @Override // com.google.android.exoplayer2.k
    public int p() {
        return this.b.p();
    }
}
