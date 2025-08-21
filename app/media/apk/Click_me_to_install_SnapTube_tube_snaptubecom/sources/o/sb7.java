package o;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
/* loaded from: classes2.dex */
public abstract class sb7 extends bb7 implements hs7 {
    public final String n;

    public sb7(String str) {
        super(new ks7[2], new ms7[2]);
        this.n = str;
        q(1024);
    }

    @Override // o.bb7
    /* renamed from: r */
    public final ks7 c() {
        return new ks7();
    }

    @Override // o.bb7
    /* renamed from: s */
    public final ms7 d() {
        return new tb7(this);
    }

    @Override // o.bb7
    /* renamed from: t */
    public final SubtitleDecoderException e(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    @Override // o.bb7
    /* renamed from: u */
    public final SubtitleDecoderException f(ks7 ks7Var, ms7 ms7Var, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) ju.e(ks7Var.c);
            ms7Var.l(ks7Var.e, v(byteBuffer.array(), byteBuffer.limit(), z), ks7Var.h);
            ms7Var.c(Integer.MIN_VALUE);
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }

    public abstract es7 v(byte[] bArr, int i, boolean z);

    public final void w(ms7 ms7Var) {
        super.n(ms7Var);
    }

    @Override // o.hs7
    public void setPositionUs(long j) {
    }
}
