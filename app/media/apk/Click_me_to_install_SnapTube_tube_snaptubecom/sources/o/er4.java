package o;

import java.io.Closeable;
import java.util.zip.Deflater;
import o.qd0;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class er4 implements Closeable {
    public final boolean a;
    public final qd0 b;
    public final Deflater c;
    public final vi1 d;

    public er4(boolean z) {
        this.a = z;
        qd0 qd0Var = new qd0();
        this.b = qd0Var;
        Deflater deflater = new Deflater(-1, true);
        this.c = deflater;
        this.d = new vi1((zc7) qd0Var, deflater);
    }

    public final void a(qd0 qd0Var) {
        ByteString byteString;
        cr3.f(qd0Var, "buffer");
        if (this.b.x() == 0) {
            if (this.a) {
                this.c.reset();
            }
            this.d.s(qd0Var, qd0Var.x());
            this.d.flush();
            qd0 qd0Var2 = this.b;
            byteString = fr4.a;
            if (b(qd0Var2, byteString)) {
                long x = this.b.x() - 4;
                qd0.c v = qd0.v(this.b, null, 1, null);
                try {
                    v.c(x);
                    bu0.a(v, null);
                } finally {
                }
            } else {
                this.b.writeByte(0);
            }
            qd0 qd0Var3 = this.b;
            qd0Var.s(qd0Var3, qd0Var3.x());
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final boolean b(qd0 qd0Var, ByteString byteString) {
        return qd0Var.p(qd0Var.x() - byteString.size(), byteString);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.d.close();
    }
}
