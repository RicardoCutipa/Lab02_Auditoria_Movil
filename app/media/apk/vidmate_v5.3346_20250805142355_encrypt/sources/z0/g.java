package z0;

import z0.a;
/* loaded from: classes.dex */
public final class g implements a.InterfaceC0068a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f4833a;

    public g(b bVar) {
        this.f4833a = bVar;
    }

    @Override // z0.a.InterfaceC0068a
    public final void a(boolean z5) {
        k1.b bVar = this.f4833a.f4828f;
        bVar.sendMessage(bVar.obtainMessage(1, Boolean.valueOf(z5)));
    }
}
