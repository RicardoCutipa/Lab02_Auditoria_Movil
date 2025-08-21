package o;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import o.h17;
/* loaded from: classes2.dex */
public final class yu4 implements com.google.android.exoplayer2.extractor.mp3.a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public yu4(long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = C.a(jArr2[jArr2.length - 1]);
    }

    public static yu4 a(long j, MlltFrame mlltFrame) {
        int length = mlltFrame.e.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j2 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += mlltFrame.c + mlltFrame.e[i3];
            j2 += mlltFrame.d + mlltFrame.f[i3];
            jArr[i2] = j;
            jArr2[i2] = j2;
        }
        return new yu4(jArr, jArr2);
    }

    public static Pair b(long j, long[] jArr, long[] jArr2) {
        double d;
        int i = ni8.i(jArr, j, true, true);
        long j2 = jArr[i];
        long j3 = jArr2[i];
        int i2 = i + 1;
        if (i2 == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i2];
        long j5 = jArr2[i2];
        if (j4 == j2) {
            d = 0.0d;
        } else {
            d = (j - j2) / (j4 - j2);
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) (d * (j5 - j3))) + j3));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.a
    public long c() {
        return -1L;
    }

    @Override // o.h17
    public long getDurationUs() {
        return this.c;
    }

    @Override // o.h17
    public h17.a getSeekPoints(long j) {
        Pair b = b(C.b(ni8.s(j, 0L, this.c)), this.b, this.a);
        return new h17.a(new j17(C.a(((Long) b.first).longValue()), ((Long) b.second).longValue()));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.a
    public long getTimeUs(long j) {
        return C.a(((Long) b(j, this.a, this.b).second).longValue());
    }

    @Override // o.h17
    public boolean isSeekable() {
        return true;
    }
}
