package o;

import android.graphics.Typeface;
/* loaded from: classes2.dex */
public final class fh0 extends jz7 {
    public final Typeface a;
    public final a b;
    public boolean c;

    /* loaded from: classes2.dex */
    public interface a {
        void a(Typeface typeface);
    }

    public fh0(a aVar, Typeface typeface) {
        this.a = typeface;
        this.b = aVar;
    }

    @Override // o.jz7
    public void a(int i) {
        d(this.a);
    }

    @Override // o.jz7
    public void b(Typeface typeface, boolean z) {
        d(typeface);
    }

    public void c() {
        this.c = true;
    }

    public final void d(Typeface typeface) {
        if (!this.c) {
            this.b.a(typeface);
        }
    }
}
