package m5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* compiled from: Http2Connection.java */
/* loaded from: classes.dex */
public final class i extends h5.b {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2595b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f2596c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ g f2597d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(g gVar, Object[] objArr, int i6, ArrayList arrayList, boolean z5) {
        super("OkHttp %s Push Headers[%s]", objArr);
        this.f2597d = gVar;
        this.f2595b = i6;
        this.f2596c = arrayList;
    }

    @Override // h5.b
    public final void a() {
        this.f2597d.f2567j.getClass();
        try {
            this.f2597d.f2575r.I(this.f2595b, 6);
            synchronized (this.f2597d) {
                this.f2597d.f2577t.remove(Integer.valueOf(this.f2595b));
            }
        } catch (IOException unused) {
        }
    }
}
