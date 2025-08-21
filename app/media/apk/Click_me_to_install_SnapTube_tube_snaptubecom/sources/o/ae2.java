package o;

import java.io.IOException;
/* loaded from: classes5.dex */
public class ae2 extends eq2 {
    public final vu2 b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae2(zc7 zc7Var, vu2 vu2Var) {
        super(zc7Var);
        cr3.f(zc7Var, "delegate");
        cr3.f(vu2Var, "onException");
        this.b = vu2Var;
    }

    @Override // o.eq2, o.zc7, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.c) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.c = true;
            this.b.invoke(e);
        }
    }

    @Override // o.eq2, o.zc7, java.io.Flushable
    public void flush() {
        if (this.c) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.c = true;
            this.b.invoke(e);
        }
    }

    @Override // o.eq2, o.zc7
    public void s(qd0 qd0Var, long j) {
        cr3.f(qd0Var, "source");
        if (this.c) {
            qd0Var.skip(j);
            return;
        }
        try {
            super.s(qd0Var, j);
        } catch (IOException e) {
            this.c = true;
            this.b.invoke(e);
        }
    }
}
