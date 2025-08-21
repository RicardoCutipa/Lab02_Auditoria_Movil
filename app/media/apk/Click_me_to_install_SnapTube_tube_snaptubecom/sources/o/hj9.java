package o;

import java.util.HashMap;
import java.util.concurrent.Executor;
/* loaded from: classes4.dex */
public abstract class hj9 {
    public static Object b = new Object();
    public volatile Object a;

    static {
        new HashMap();
    }

    public hj9(String str) {
        this(null, cj9.b(str), ij9.a);
    }

    public final Object a() {
        Object obj = this.a;
        if (obj == b) {
            synchronized (this) {
                try {
                    obj = this.a;
                    if (obj == b) {
                        obj = b();
                        this.a = obj;
                    }
                } finally {
                }
            }
        }
        return obj;
    }

    public abstract Object b();

    public hj9(Executor executor, String str, kj9 kj9Var) {
        this.a = b;
        cj9.a(kj9Var);
    }
}
