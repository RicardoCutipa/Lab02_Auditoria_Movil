package o;

import android.view.View;
/* loaded from: classes2.dex */
public final class lq4 {
    public String a;
    public int b;
    public a c;
    public a d;
    public boolean e;

    /* loaded from: classes2.dex */
    public interface a {
        void a(View view, lq4 lq4Var);
    }

    public final a a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final a c() {
        return this.d;
    }

    public final boolean d() {
        return this.e;
    }

    public final String e() {
        return this.a;
    }

    public final lq4 f(a aVar) {
        this.c = aVar;
        return this;
    }

    public final lq4 g(boolean z) {
        this.e = z;
        return this;
    }

    public final lq4 h(int i) {
        this.b = i;
        return this;
    }

    public final lq4 i(String str) {
        this.a = str;
        return this;
    }
}
