package o;

import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public class me0 implements oj6 {
    public final com.bumptech.glide.load.resource.bitmap.b a;

    public me0(com.bumptech.glide.load.resource.bitmap.b bVar) {
        this.a = bVar;
    }

    @Override // o.oj6
    /* renamed from: c */
    public jj6 a(ByteBuffer byteBuffer, int i, int i2, pj5 pj5Var) {
        return this.a.g(byteBuffer, i, i2, pj5Var);
    }

    @Override // o.oj6
    /* renamed from: d */
    public boolean b(ByteBuffer byteBuffer, pj5 pj5Var) {
        return this.a.q(byteBuffer);
    }
}
