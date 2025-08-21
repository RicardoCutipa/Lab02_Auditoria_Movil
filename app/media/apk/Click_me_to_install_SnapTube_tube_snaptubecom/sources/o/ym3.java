package o;

import android.graphics.ImageDecoder;
import java.io.InputStream;
/* loaded from: classes.dex */
public final class ym3 implements oj6 {
    public final ja0 a = new ja0();

    @Override // o.oj6
    /* renamed from: c */
    public jj6 a(InputStream inputStream, int i, int i2, pj5 pj5Var) {
        ImageDecoder.Source createSource;
        createSource = ImageDecoder.createSource(se0.b(inputStream));
        return this.a.c(createSource, i, i2, pj5Var);
    }

    @Override // o.oj6
    /* renamed from: d */
    public boolean b(InputStream inputStream, pj5 pj5Var) {
        return true;
    }
}
