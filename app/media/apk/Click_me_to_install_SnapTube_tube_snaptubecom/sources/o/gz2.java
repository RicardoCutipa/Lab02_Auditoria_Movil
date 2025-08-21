package o;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.GradientType;
/* loaded from: classes.dex */
public class gz2 implements i41 {
    public final GradientType a;
    public final Path.FillType b;
    public final hi c;
    public final ii d;
    public final li e;
    public final li f;
    public final String g;
    public final gi h;
    public final gi i;
    public final boolean j;

    public gz2(String str, GradientType gradientType, Path.FillType fillType, hi hiVar, ii iiVar, li liVar, li liVar2, gi giVar, gi giVar2, boolean z) {
        this.a = gradientType;
        this.b = fillType;
        this.c = hiVar;
        this.d = iiVar;
        this.e = liVar;
        this.f = liVar2;
        this.g = str;
        this.h = giVar;
        this.i = giVar2;
        this.j = z;
    }

    @Override // o.i41
    public p31 a(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar) {
        return new hz2(lottieDrawable, aVar, this);
    }

    public li b() {
        return this.f;
    }

    public Path.FillType c() {
        return this.b;
    }

    public hi d() {
        return this.c;
    }

    public GradientType e() {
        return this.a;
    }

    public String f() {
        return this.g;
    }

    public ii g() {
        return this.d;
    }

    public li h() {
        return this.e;
    }

    public boolean i() {
        return this.j;
    }
}
