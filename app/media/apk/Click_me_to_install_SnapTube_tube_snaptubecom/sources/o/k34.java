package o;

import java.util.ArrayList;
import kotlinx.coroutines.channels.AbstractChannel;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import o.j1;
/* loaded from: classes5.dex */
public class k34 extends AbstractChannel {
    public k34(vu2 vu2Var) {
        super(vu2Var);
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public final boolean P() {
        return true;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public final boolean Q() {
        return true;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public void U(Object obj, cu0 cu0Var) {
        UndeliveredElementException undeliveredElementException = null;
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                m27 m27Var = (m27) obj;
                if (m27Var instanceof j1.a) {
                    vu2 vu2Var = this.a;
                    if (vu2Var != null) {
                        undeliveredElementException = OnUndeliveredElementKt.c(vu2Var, ((j1.a) m27Var).d, null);
                    }
                } else {
                    m27Var.T(cu0Var);
                }
            } else {
                ArrayList arrayList = (ArrayList) obj;
                UndeliveredElementException undeliveredElementException2 = null;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    m27 m27Var2 = (m27) arrayList.get(size);
                    if (m27Var2 instanceof j1.a) {
                        vu2 vu2Var2 = this.a;
                        if (vu2Var2 != null) {
                            undeliveredElementException2 = OnUndeliveredElementKt.c(vu2Var2, ((j1.a) m27Var2).d, undeliveredElementException2);
                        } else {
                            undeliveredElementException2 = null;
                        }
                    } else {
                        m27Var2.T(cu0Var);
                    }
                }
                undeliveredElementException = undeliveredElementException2;
            }
        }
        if (undeliveredElementException == null) {
            return;
        }
        throw undeliveredElementException;
    }

    @Override // o.j1
    public final boolean u() {
        return false;
    }

    @Override // o.j1
    public final boolean v() {
        return false;
    }

    @Override // o.j1
    public Object x(Object obj) {
        gd6 A;
        do {
            Object x = super.x(obj);
            vt7 vt7Var = y.b;
            if (x == vt7Var) {
                return vt7Var;
            }
            if (x == y.c) {
                A = A(obj);
                if (A == null) {
                    return vt7Var;
                }
            } else if (x instanceof cu0) {
                return x;
            } else {
                throw new IllegalStateException(("Invalid offerInternal result " + x).toString());
            }
        } while (!(A instanceof cu0));
        return A;
    }
}
