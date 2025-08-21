package o;

import io.protostuff.UninitializedMessageException;
import java.util.ArrayList;
/* loaded from: classes5.dex */
public final class lz2 extends gj2 implements pm3, vu6 {
    public final ArrayList b;
    public int c;
    public vu6 d;
    public boolean e;

    public lz2(ie0 ie0Var) {
        super(ie0Var);
        this.c = -1;
        this.e = false;
        this.b = new ArrayList();
    }

    @Override // o.pm3
    public void a(int i, vu6 vu6Var) {
        if (!this.e) {
            pm3 pm3Var = this.a;
            ((ie0) pm3Var).o(((ie0) pm3Var).f());
        }
    }

    @Override // o.pm3
    public int b(vu6 vu6Var) {
        int b = ((ie0) this.a).b(vu6Var);
        if (l49.b(((ie0) this.a).f()) == 6) {
            this.c = ((ie0) this.a).n();
            this.e = true;
        } else {
            this.e = false;
        }
        return b;
    }

    @Override // o.pm3
    public Object c(Object obj, vu6 vu6Var) {
        if (this.e) {
            return this.b.get(this.c);
        }
        this.d = vu6Var;
        if (obj == null) {
            obj = vu6Var.newMessage();
        }
        this.b.add(obj);
        ((ie0) this.a).c(obj, this);
        return obj;
    }

    @Override // o.vu6
    public boolean isInitialized(Object obj) {
        return true;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, Object obj) {
        vu6 vu6Var = this.d;
        vu6Var.mergeFrom(this, obj);
        if (vu6Var.isInitialized(obj)) {
            this.d = vu6Var;
            return;
        }
        throw new UninitializedMessageException(obj, vu6Var);
    }

    @Override // o.vu6
    public Object newMessage() {
        throw new UnsupportedOperationException();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, Object obj) {
        throw new UnsupportedOperationException();
    }
}
