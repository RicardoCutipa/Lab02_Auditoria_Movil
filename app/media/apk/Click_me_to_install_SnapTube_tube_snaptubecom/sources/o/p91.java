package o;

import com.google.android.material.appbar.AppBarLayout;
/* loaded from: classes2.dex */
public abstract class p91 implements AppBarLayout.d {
    public static final a c = new a(null);
    public static final int d = 1;
    public static final int e = 2;
    public final float a = 0.4f;
    public float b;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final int a() {
            return p91.d;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public abstract void b(float f);

    public abstract void c(int i);

    @Override // com.google.android.material.appbar.AppBarLayout.d, com.google.android.material.appbar.AppBarLayout.c
    public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        cr3.f(appBarLayout, "appBarLayout");
        float abs = Math.abs(i / appBarLayout.getTotalScrollRange());
        b(abs);
        float f = this.a;
        if (abs > f) {
            if (this.b <= f) {
                this.b = abs;
                c(d);
            }
        } else if (this.b > f) {
            this.b = abs;
            c(e);
        }
    }
}
