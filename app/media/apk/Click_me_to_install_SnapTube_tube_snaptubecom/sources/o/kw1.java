package o;

import com.bumptech.glide.load.DataSource;
/* loaded from: classes.dex */
public class kw1 implements f88 {
    public final int a;
    public final boolean b;
    public lw1 c;

    /* loaded from: classes.dex */
    public static class a {
        public final int a;
        public boolean b;

        public a() {
            this(300);
        }

        public kw1 a() {
            return new kw1(this.a, this.b);
        }

        public a b(boolean z) {
            this.b = z;
            return this;
        }

        public a(int i) {
            this.a = i;
        }
    }

    public kw1(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // o.f88
    public d88 a(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE) {
            return d55.b();
        }
        return b();
    }

    public final d88 b() {
        if (this.c == null) {
            this.c = new lw1(this.a, this.b);
        }
        return this.c;
    }
}
