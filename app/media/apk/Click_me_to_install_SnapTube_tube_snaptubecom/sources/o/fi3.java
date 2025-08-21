package o;

import com.google.android.exoplayer2.metadata.Metadata;
import java.io.EOFException;
import o.ei3;
/* loaded from: classes2.dex */
public final class fi3 {
    public final em5 a = new em5(10);

    public Metadata a(mb2 mb2Var, ei3.a aVar) {
        Metadata metadata = null;
        int i = 0;
        while (true) {
            try {
                mb2Var.peekFully(this.a.a, 0, 10);
                this.a.M(0);
                if (this.a.C() != 4801587) {
                    break;
                }
                this.a.N(3);
                int y = this.a.y();
                int i2 = y + 10;
                if (metadata == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.a.a, 0, bArr, 0, 10);
                    mb2Var.peekFully(bArr, 10, y);
                    metadata = new ei3(aVar).d(bArr, i2);
                } else {
                    mb2Var.advancePeekPosition(y);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        mb2Var.resetPeekPosition();
        mb2Var.advancePeekPosition(i);
        return metadata;
    }
}
