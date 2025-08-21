package o;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes2.dex */
public class jy2 {
    public static volatile jy2 b;
    public final Set a = new HashSet();

    public static jy2 a() {
        jy2 jy2Var = b;
        if (jy2Var == null) {
            synchronized (jy2.class) {
                try {
                    jy2Var = b;
                    if (jy2Var == null) {
                        jy2Var = new jy2();
                        b = jy2Var;
                    }
                } finally {
                }
            }
        }
        return jy2Var;
    }

    public Set b() {
        Set unmodifiableSet;
        synchronized (this.a) {
            unmodifiableSet = Collections.unmodifiableSet(this.a);
        }
        return unmodifiableSet;
    }
}
