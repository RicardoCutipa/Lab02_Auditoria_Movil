package o;

import com.airbnb.lottie.LottieDrawable;
/* loaded from: classes.dex */
public class ud6 implements i41 {
    public final String a;
    public final ui b;
    public final ui c;
    public final gi d;
    public final boolean e;

    public ud6(String str, ui uiVar, ui uiVar2, gi giVar, boolean z) {
        this.a = str;
        this.b = uiVar;
        this.c = uiVar2;
        this.d = giVar;
        this.e = z;
    }

    @Override // o.i41
    public p31 a(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar) {
        return new td6(lottieDrawable, aVar, this);
    }

    public gi b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public ui d() {
        return this.b;
    }

    public ui e() {
        return this.c;
    }

    public boolean f() {
        return this.e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.c + '}';
    }
}
