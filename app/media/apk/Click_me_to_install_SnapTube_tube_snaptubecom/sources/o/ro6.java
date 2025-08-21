package o;

import com.google.android.exoplayer2.upstream.a;
/* loaded from: classes3.dex */
public final class ro6 implements a.InterfaceC0227a {
    public final r78 a;

    public ro6() {
        this(null);
    }

    @Override // com.google.android.exoplayer2.upstream.a.InterfaceC0227a
    public com.google.android.exoplayer2.upstream.a createDataSource() {
        return new qo6(this.a);
    }

    public ro6(r78 r78Var) {
        this.a = r78Var;
    }
}
