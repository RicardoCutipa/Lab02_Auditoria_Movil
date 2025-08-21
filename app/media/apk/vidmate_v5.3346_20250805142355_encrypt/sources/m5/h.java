package m5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* compiled from: Http2Connection.java */
/* loaded from: classes.dex */
public final class h extends h5.b {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2592b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f2593c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ g f2594d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(g gVar, Object[] objArr, int i6, ArrayList arrayList) {
        super("OkHttp %s Push Request[%s]", objArr);
        this.f2594d = gVar;
        this.f2592b = i6;
        this.f2593c = arrayList;
    }

    @Override // h5.b
    public final void a() {
        this.f2594d.f2567j.getClass();
        try {
            this.f2594d.f2575r.I(this.f2592b, 6);
            synchronized (this.f2594d) {
                this.f2594d.f2577t.remove(Integer.valueOf(this.f2592b));
            }
        } catch (IOException unused) {
        }
    }
}
