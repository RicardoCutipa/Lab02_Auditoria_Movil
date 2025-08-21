package o;
/* loaded from: classes2.dex */
public final class kp1 implements a76 {
    public static final Object c = new Object();
    public volatile a76 a;
    public volatile Object b = c;

    public kp1(a76 a76Var) {
        this.a = a76Var;
    }

    public static a76 a(a76 a76Var) {
        x16.b(a76Var);
        if (a76Var instanceof kp1) {
            return a76Var;
        }
        return new kp1(a76Var);
    }

    public static Object b(Object obj, Object obj2) {
        if (obj != c && !(obj instanceof zp4) && obj != obj2) {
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
                        this.b = b(this.b, obj);
                        this.a = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
