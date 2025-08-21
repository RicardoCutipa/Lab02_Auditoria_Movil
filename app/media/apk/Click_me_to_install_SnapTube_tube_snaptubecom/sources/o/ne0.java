package o;

import android.graphics.ImageDecoder;
import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public final class ne0 implements oj6 {
    public final ja0 a = new ja0();

    @Override // o.oj6
    /* renamed from: c */
    public jj6 a(ByteBuffer byteBuffer, int i, int i2, pj5 pj5Var) {
        ImageDecoder.Source createSource;
        createSource = ImageDecoder.createSource(byteBuffer);
        return this.a.c(createSource, i, i2, pj5Var);
    }

    @Override // o.oj6
    /* renamed from: d */
    public boolean b(ByteBuffer byteBuffer, pj5 pj5Var) {
        return true;
    }
}
