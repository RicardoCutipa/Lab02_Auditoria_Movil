package o;

import java.io.Closeable;
import java.util.zip.Inflater;
/* loaded from: classes5.dex */
public final class hr4 implements Closeable {
    public final boolean a;
    public final qd0 b;
    public final Inflater c;
    public final wl3 d;

    public hr4(boolean z) {
        this.a = z;
        qd0 qd0Var = new qd0();
        this.b = qd0Var;
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        this.d = new wl3((bi7) qd0Var, inflater);
    }

    public final void a(qd0 qd0Var) {
        cr3.f(qd0Var, "buffer");
        if (this.b.x() == 0) {
            if (this.a) {
                this.c.reset();
            }
            this.b.O(qd0Var);
            this.b.writeInt(65535);
            long bytesRead = this.c.getBytesRead() + this.b.x();
            do {
                this.d.a(qd0Var, Long.MAX_VALUE);
            } while (this.c.getBytesRead() < bytesRead);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.d.close();
    }
}
