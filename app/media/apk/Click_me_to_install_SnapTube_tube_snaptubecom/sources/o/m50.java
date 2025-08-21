package o;

import o.ho0;
/* loaded from: classes2.dex */
public final class m50 implements ho0.b {
    public final int[] a;
    public final com.google.android.exoplayer2.source.m[] b;

    public m50(int[] iArr, com.google.android.exoplayer2.source.m[] mVarArr) {
        this.a = iArr;
        this.b = mVarArr;
    }

    public int[] a() {
        int[] iArr = new int[this.b.length];
        int i = 0;
        while (true) {
            com.google.android.exoplayer2.source.m[] mVarArr = this.b;
            if (i < mVarArr.length) {
                com.google.android.exoplayer2.source.m mVar = mVarArr[i];
                if (mVar != null) {
                    iArr[i] = mVar.A();
                }
                i++;
            } else {
                return iArr;
            }
        }
    }

    public void b(long j) {
        com.google.android.exoplayer2.source.m[] mVarArr;
        for (com.google.android.exoplayer2.source.m mVar : this.b) {
            if (mVar != null) {
                mVar.T(j);
            }
        }
    }

    @Override // o.ho0.b
    public x68 track(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i3 < iArr.length) {
                if (i2 == iArr[i3]) {
                    return this.b[i3];
                }
                i3++;
            } else {
                ga4.c("BaseMediaChunkOutput", "Unmatched track of type: " + i2);
                return new xx1();
            }
        }
    }
}
