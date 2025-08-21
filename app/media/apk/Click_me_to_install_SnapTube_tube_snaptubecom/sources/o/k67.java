package o;

import com.airbnb.lottie.LottieDrawable;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public class k67 implements i41 {
    public final String a;
    public final List b;
    public final boolean c;

    public k67(String str, List list, boolean z) {
        this.a = str;
        this.b = list;
        this.c = z;
    }

    @Override // o.i41
    public p31 a(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar) {
        return new q31(lottieDrawable, aVar, this);
    }

    public List b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.a + "' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }
}
