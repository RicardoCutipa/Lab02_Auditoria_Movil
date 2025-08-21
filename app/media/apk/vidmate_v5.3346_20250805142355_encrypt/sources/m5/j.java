package m5;

import java.io.IOException;
import m5.s;
/* compiled from: Http2Connection.java */
/* loaded from: classes.dex */
public final class j extends h5.b {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2598b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ q5.d f2599c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f2600d;
    public final /* synthetic */ g e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(g gVar, Object[] objArr, int i6, q5.d dVar, int i7, boolean z5) {
        super("OkHttp %s Push Data[%s]", objArr);
        this.e = gVar;
        this.f2598b = i6;
        this.f2599c = dVar;
        this.f2600d = i7;
    }

    @Override // h5.b
    public final void a() {
        try {
            s.a aVar = this.e.f2567j;
            q5.d dVar = this.f2599c;
            int i6 = this.f2600d;
            aVar.getClass();
            dVar.skip(i6);
            this.e.f2575r.I(this.f2598b, 6);
            synchronized (this.e) {
                this.e.f2577t.remove(Integer.valueOf(this.f2598b));
            }
        } catch (IOException unused) {
        }
    }
}
