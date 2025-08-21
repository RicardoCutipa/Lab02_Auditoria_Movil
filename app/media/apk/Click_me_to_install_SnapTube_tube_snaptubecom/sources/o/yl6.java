package o;

import com.airbnb.lottie.LottieDrawable;
/* loaded from: classes.dex */
public class yl6 implements i41 {
    public final String a;
    public final ui b;

    public yl6(String str, ui uiVar) {
        this.a = str;
        this.b = uiVar;
    }

    @Override // o.i41
    public p31 a(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar) {
        return new zl6(lottieDrawable, aVar, this);
    }

    public ui b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }
}
