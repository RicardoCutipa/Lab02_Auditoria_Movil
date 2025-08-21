package o;
/* loaded from: classes.dex */
public abstract class ln7 {

    /* loaded from: classes.dex */
    public static class b extends ln7 {
        public volatile boolean a;

        public b() {
            super();
        }

        @Override // o.ln7
        public void b(boolean z) {
            this.a = z;
        }

        @Override // o.ln7
        public void c() {
            if (!this.a) {
                return;
            }
            throw new IllegalStateException("Already released");
        }
    }

    public ln7() {
    }

    public static ln7 a() {
        return new b();
    }

    public abstract void b(boolean z);

    public abstract void c();
}
