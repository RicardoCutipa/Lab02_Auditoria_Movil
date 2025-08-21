package o;
/* loaded from: classes2.dex */
public class j14 implements b76 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile b76 b;

    public j14(b76 b76Var) {
        this.b = b76Var;
    }

    @Override // o.b76
    public Object get() {
        Object obj = this.a;
        Object obj2 = c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.a;
                    if (obj == obj2) {
                        obj = this.b.get();
                        this.a = obj;
                        this.b = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
