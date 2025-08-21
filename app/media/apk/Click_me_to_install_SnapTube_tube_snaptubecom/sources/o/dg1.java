package o;

import com.google.android.exoplayer2.upstream.a;
/* loaded from: classes2.dex */
public final class dg1 implements e43 {
    public final a.InterfaceC0227a a;

    public dg1(a.InterfaceC0227a interfaceC0227a) {
        this.a = interfaceC0227a;
    }

    @Override // o.e43
    public com.google.android.exoplayer2.upstream.a a(int i) {
        return this.a.createDataSource();
    }
}
