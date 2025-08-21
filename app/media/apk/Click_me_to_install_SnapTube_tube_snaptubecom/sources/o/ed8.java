package o;

import android.graphics.Bitmap;
/* loaded from: classes.dex */
public final class ed8 implements oj6 {
    @Override // o.oj6
    /* renamed from: c */
    public jj6 a(Bitmap bitmap, int i, int i2, pj5 pj5Var) {
        return new a(bitmap);
    }

    @Override // o.oj6
    /* renamed from: d */
    public boolean b(Bitmap bitmap, pj5 pj5Var) {
        return true;
    }

    /* loaded from: classes.dex */
    public static final class a implements jj6 {
        public final Bitmap a;

        public a(Bitmap bitmap) {
            this.a = bitmap;
        }

        @Override // o.jj6
        public int a() {
            return oi8.h(this.a);
        }

        @Override // o.jj6
        /* renamed from: b */
        public Bitmap get() {
            return this.a;
        }

        @Override // o.jj6
        public Class e() {
            return Bitmap.class;
        }

        @Override // o.jj6
        public void c() {
        }
    }
}
