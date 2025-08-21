package o;

import com.google.android.exoplayer2.Format;
import java.io.EOFException;
import o.x68;
/* loaded from: classes2.dex */
public final class xx1 implements x68 {
    @Override // o.x68
    public int b(mb2 mb2Var, int i, boolean z) {
        int skip = mb2Var.skip(i);
        if (skip == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return skip;
    }

    @Override // o.x68
    public void d(em5 em5Var, int i) {
        em5Var.N(i);
    }

    @Override // o.x68
    public void c(Format format) {
    }

    @Override // o.x68
    public void a(long j, int i, int i2, int i3, x68.a aVar) {
    }
}
