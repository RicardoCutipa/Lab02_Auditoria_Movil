package o;
/* loaded from: classes.dex */
public abstract class cy2 {

    /* loaded from: classes.dex */
    public class a implements b {
        public volatile Object a;
        public final /* synthetic */ b b;

        public a(b bVar) {
            this.b = bVar;
        }

        @Override // o.cy2.b
        public Object get() {
            if (this.a == null) {
                synchronized (this) {
                    try {
                        if (this.a == null) {
                            this.a = w16.d(this.b.get());
                        }
                    } finally {
                    }
                }
            }
            return this.a;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        Object get();
    }

    public static b a(b bVar) {
        return new a(bVar);
    }
}
