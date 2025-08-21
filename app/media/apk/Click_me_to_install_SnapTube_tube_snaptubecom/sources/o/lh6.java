package o;

import com.airbnb.lottie.LottieDrawable;
/* loaded from: classes.dex */
public class lh6 implements i41 {
    public final String a;
    public final gi b;
    public final gi c;
    public final si d;
    public final boolean e;

    public lh6(String str, gi giVar, gi giVar2, si siVar, boolean z) {
        this.a = str;
        this.b = giVar;
        this.c = giVar2;
        this.d = siVar;
        this.e = z;
    }

    @Override // o.i41
    public p31 a(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar) {
        return new mh6(lottieDrawable, aVar, this);
    }

    public gi b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public gi d() {
        return this.c;
    }

    public si e() {
        return this.d;
    }

    public boolean f() {
        return this.e;
    }
}
