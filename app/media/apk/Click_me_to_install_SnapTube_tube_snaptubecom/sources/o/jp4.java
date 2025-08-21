package o;
/* loaded from: classes4.dex */
public class jp4 implements rc8 {
    public final com.google.android.exoplayer2.upstream.a a;

    public jp4(com.google.android.exoplayer2.upstream.a aVar) {
        this.a = aVar;
    }

    @Override // o.rc8
    public int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
