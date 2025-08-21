package o;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
/* loaded from: classes.dex */
public class i67 implements i41 {
    public final boolean a;
    public final Path.FillType b;
    public final String c;
    public final fi d;
    public final ii e;
    public final boolean f;

    public i67(String str, boolean z, Path.FillType fillType, fi fiVar, ii iiVar, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = fiVar;
        this.e = iiVar;
        this.f = z2;
    }

    @Override // o.i41
    public p31 a(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar) {
        return new zi2(lottieDrawable, aVar, this);
    }

    public fi b() {
        return this.d;
    }

    public Path.FillType c() {
        return this.b;
    }

    public String d() {
        return this.c;
    }

    public ii e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.a + '}';
    }
}
