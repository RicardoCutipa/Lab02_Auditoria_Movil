package n3;

import n3.a;
/* compiled from: AbstractRequest.java */
/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f3216a;

    public b(a aVar) {
        this.f3216a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object a6 = this.f3216a.a();
        a.HandlerC0042a handlerC0042a = a.f3204i;
        handlerC0042a.sendMessage(handlerC0042a.obtainMessage(0, new a.b(this.f3216a, a6)));
    }
}
