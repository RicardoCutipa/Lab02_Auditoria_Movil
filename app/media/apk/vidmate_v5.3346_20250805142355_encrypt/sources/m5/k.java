package m5;
/* compiled from: Http2Connection.java */
/* loaded from: classes.dex */
public final class k extends h5.b {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2601b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g f2602c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(g gVar, Object[] objArr, int i6, int i7) {
        super("OkHttp %s Push Reset[%s]", objArr);
        this.f2602c = gVar;
        this.f2601b = i6;
    }

    @Override // h5.b
    public final void a() {
        this.f2602c.f2567j.getClass();
        synchronized (this.f2602c) {
            this.f2602c.f2577t.remove(Integer.valueOf(this.f2601b));
        }
    }
}
