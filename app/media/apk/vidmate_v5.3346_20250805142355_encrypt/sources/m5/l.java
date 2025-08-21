package m5;

import java.io.IOException;
import m5.g;
/* compiled from: Http2Connection.java */
/* loaded from: classes.dex */
public final class l extends h5.b {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ p f2603b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g.e f2604c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(g.e eVar, Object[] objArr, p pVar) {
        super("OkHttp %s stream %d", objArr);
        this.f2604c = eVar;
        this.f2603b = pVar;
    }

    @Override // h5.b
    public final void a() {
        try {
            g.this.f2560b.b(this.f2603b);
        } catch (IOException e) {
            n5.e eVar = n5.e.f3243a;
            StringBuilder c6 = c.b.c("Http2Connection.Listener failure for ");
            c6.append(g.this.f2562d);
            eVar.l(4, c6.toString(), e);
            try {
                this.f2603b.c(2);
            } catch (IOException unused) {
            }
        }
    }
}
