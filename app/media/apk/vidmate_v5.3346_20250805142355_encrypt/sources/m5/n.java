package m5;

import java.io.IOException;
import java.util.concurrent.ThreadPoolExecutor;
import m5.g;
/* compiled from: Http2Connection.java */
/* loaded from: classes.dex */
public final class n extends h5.b {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t f2606b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g.e f2607c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(g.e eVar, Object[] objArr, t tVar) {
        super("OkHttp %s ACK Settings", objArr);
        this.f2607c = eVar;
        this.f2606b = tVar;
    }

    @Override // h5.b
    public final void a() {
        try {
            g.this.f2575r.a(this.f2606b);
        } catch (IOException unused) {
            g gVar = g.this;
            ThreadPoolExecutor threadPoolExecutor = g.f2558u;
            gVar.m();
        }
    }
}
