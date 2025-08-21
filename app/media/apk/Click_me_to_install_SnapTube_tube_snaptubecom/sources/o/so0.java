package o;

import com.airbnb.lottie.LottieDrawable;
/* loaded from: classes.dex */
public class so0 implements i41 {
    public final String a;
    public final ui b;
    public final li c;
    public final boolean d;
    public final boolean e;

    public so0(String str, ui uiVar, li liVar, boolean z, boolean z2) {
        this.a = str;
        this.b = uiVar;
        this.c = liVar;
        this.d = z;
        this.e = z2;
    }

    @Override // o.i41
    public p31 a(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar) {
        return new s12(lottieDrawable, aVar, this);
    }

    public String b() {
        return this.a;
    }

    public ui c() {
        return this.b;
    }

    public li d() {
        return this.c;
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return this.d;
    }
}
