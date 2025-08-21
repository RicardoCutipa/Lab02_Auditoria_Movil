package o;

import java.io.EOFException;
/* loaded from: classes5.dex */
public abstract class bi8 {
    public static final boolean a(qd0 qd0Var) {
        cr3.f(qd0Var, "<this>");
        try {
            qd0 qd0Var2 = new qd0();
            qd0Var.g(qd0Var2, 0L, tb6.h(qd0Var.x(), 64L));
            int i = 0;
            while (i < 16) {
                i++;
                if (!qd0Var2.exhausted()) {
                    int readUtf8CodePoint = qd0Var2.readUtf8CodePoint();
                    if (Character.isISOControl(readUtf8CodePoint) && !Character.isWhitespace(readUtf8CodePoint)) {
                        return false;
                    }
                } else {
                    return true;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
