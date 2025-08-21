package o;

import com.airbnb.lottie.LottieDrawable;
/* loaded from: classes.dex */
public class p67 implements i41 {
    public final String a;
    public final int b;
    public final ni c;
    public final boolean d;

    public p67(String str, int i, ni niVar, boolean z) {
        this.a = str;
        this.b = i;
        this.c = niVar;
        this.d = z;
    }

    @Override // o.i41
    public p31 a(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar) {
        return new f67(lottieDrawable, aVar, this);
    }

    public String b() {
        return this.a;
    }

    public ni c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public String toString() {
        return "ShapePath{name=" + this.a + ", index=" + this.b + '}';
    }
}
