package m2;
/* compiled from: GetAuthTokenListener.java */
/* loaded from: classes.dex */
public final class e implements i {

    /* renamed from: a  reason: collision with root package name */
    public final j f2492a;

    /* renamed from: b  reason: collision with root package name */
    public final s1.i<g> f2493b;

    public e(j jVar, s1.i<g> iVar) {
        this.f2492a = jVar;
        this.f2493b = iVar;
    }

    @Override // m2.i
    public final boolean a(n2.a aVar) {
        boolean z5;
        String str;
        if (aVar.f() == 4) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5 || this.f2492a.a(aVar)) {
            return false;
        }
        s1.i<g> iVar = this.f2493b;
        String str2 = aVar.f3188d;
        if (str2 != null) {
            Long valueOf = Long.valueOf(aVar.f3189f);
            Long valueOf2 = Long.valueOf(aVar.f3190g);
            if (valueOf == null) {
                str = " tokenExpirationTimestamp";
            } else {
                str = "";
            }
            if (valueOf2 == null) {
                str = k3.e.e(str, " tokenCreationTimestamp");
            }
            if (str.isEmpty()) {
                iVar.a(new a(str2, valueOf.longValue(), valueOf2.longValue()));
                return true;
            }
            throw new IllegalStateException(k3.e.e("Missing required properties:", str));
        }
        throw new NullPointerException("Null token");
    }

    @Override // m2.i
    public final boolean b(Exception exc) {
        this.f2493b.b(exc);
        return true;
    }
}
