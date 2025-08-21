package o;
/* loaded from: classes2.dex */
public final class z21 extends y21 implements com.google.android.exoplayer2.extractor.mp3.a {
    public z21(long j, long j2, yv4 yv4Var) {
        super(j, j2, yv4Var.f, yv4Var.c);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.a
    public long c() {
        return -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.a
    public long getTimeUs(long j) {
        return b(j);
    }
}
