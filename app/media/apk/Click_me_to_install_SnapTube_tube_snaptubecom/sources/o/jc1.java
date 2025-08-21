package o;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
/* loaded from: classes2.dex */
public abstract class jc1 extends go0 {
    public byte[] i;
    public volatile boolean j;

    public jc1(com.google.android.exoplayer2.upstream.a aVar, DataSpec dataSpec, int i, Format format, int i2, Object obj, byte[] bArr) {
        super(aVar, dataSpec, i, format, i2, obj, C.TIME_UNSET, C.TIME_UNSET);
        this.i = bArr;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void cancelLoad() {
        this.j = true;
    }

    public abstract void e(byte[] bArr, int i);

    public byte[] f() {
        return this.i;
    }

    public final void g(int i) {
        byte[] bArr = this.i;
        if (bArr == null) {
            this.i = new byte[16384];
        } else if (bArr.length < i + 16384) {
            this.i = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void load() {
        try {
            this.h.a(this.a);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.j) {
                g(i2);
                i = this.h.read(this.i, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.j) {
                e(this.i, i2);
            }
            ni8.n(this.h);
        } catch (Throwable th) {
            ni8.n(this.h);
            throw th;
        }
    }
}
