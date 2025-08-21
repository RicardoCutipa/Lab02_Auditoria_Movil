package m5;

import java.io.IOException;
/* compiled from: Http2Connection.java */
/* loaded from: classes.dex */
public final class f extends h5.b {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2555b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2556c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ g f2557d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Object[] objArr, int i6, int i7) {
        super("OkHttp %s stream %d", objArr);
        this.f2557d = gVar;
        this.f2555b = i6;
        this.f2556c = i7;
    }

    @Override // h5.b
    public final void a() {
        try {
            g gVar = this.f2557d;
            gVar.f2575r.I(this.f2555b, this.f2556c);
        } catch (IOException unused) {
            g gVar2 = this.f2557d;
            gVar2.getClass();
            try {
                gVar2.a(2, 2);
            } catch (IOException unused2) {
            }
        }
    }
}
