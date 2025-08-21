package o;

import dagger.Lazy;
/* loaded from: classes5.dex */
public final class jp1 implements a76, Lazy {
    public static final Object c = new Object();
    public volatile a76 a;
    public volatile Object b = c;

    public jp1(a76 a76Var) {
        this.a = a76Var;
    }

    public static Lazy a(a76 a76Var) {
        if (a76Var instanceof Lazy) {
            return (Lazy) a76Var;
        }
        return new jp1((a76) d26.b(a76Var));
    }

    public static a76 b(a76 a76Var) {
        d26.b(a76Var);
        if (a76Var instanceof jp1) {
            return a76Var;
        }
        return new jp1(a76Var);
    }

    private static Object c(Object obj, Object obj2) {
        if (obj != c && obj != obj2) {
            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
        }
        return obj2;
    }

    @Override // o.a76
    public Object get() {
        Object obj = this.b;
        Object obj2 = c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.b;
                    if (obj == obj2) {
                        obj = this.a.get();
                        this.b = c(this.b, obj);
                        this.a = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
