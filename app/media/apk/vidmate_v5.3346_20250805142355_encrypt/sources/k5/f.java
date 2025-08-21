package k5;

import g5.b0;
import g5.m;
import g5.r;
import g5.x;
import java.util.List;
/* compiled from: RealInterceptorChain.java */
/* loaded from: classes.dex */
public final class f implements r.a {

    /* renamed from: a  reason: collision with root package name */
    public final List<r> f2184a;

    /* renamed from: b  reason: collision with root package name */
    public final j5.f f2185b;

    /* renamed from: c  reason: collision with root package name */
    public final c f2186c;

    /* renamed from: d  reason: collision with root package name */
    public final j5.c f2187d;
    public final int e;

    /* renamed from: f  reason: collision with root package name */
    public final x f2188f;

    /* renamed from: g  reason: collision with root package name */
    public final g5.d f2189g;

    /* renamed from: h  reason: collision with root package name */
    public final m f2190h;

    /* renamed from: i  reason: collision with root package name */
    public final int f2191i;

    /* renamed from: j  reason: collision with root package name */
    public final int f2192j;

    /* renamed from: k  reason: collision with root package name */
    public final int f2193k;

    /* renamed from: l  reason: collision with root package name */
    public int f2194l;

    public f(List<r> list, j5.f fVar, c cVar, j5.c cVar2, int i6, x xVar, g5.d dVar, m mVar, int i7, int i8, int i9) {
        this.f2184a = list;
        this.f2187d = cVar2;
        this.f2185b = fVar;
        this.f2186c = cVar;
        this.e = i6;
        this.f2188f = xVar;
        this.f2189g = dVar;
        this.f2190h = mVar;
        this.f2191i = i7;
        this.f2192j = i8;
        this.f2193k = i9;
    }

    public final b0 a(x xVar) {
        return b(xVar, this.f2185b, this.f2186c, this.f2187d);
    }

    public final b0 b(x xVar, j5.f fVar, c cVar, j5.c cVar2) {
        if (this.e < this.f2184a.size()) {
            this.f2194l++;
            if (this.f2186c != null && !this.f2187d.j(xVar.f1758a)) {
                StringBuilder c6 = c.b.c("network interceptor ");
                c6.append(this.f2184a.get(this.e - 1));
                c6.append(" must retain the same host and port");
                throw new IllegalStateException(c6.toString());
            }
            if (this.f2186c != null && this.f2194l > 1) {
                StringBuilder c7 = c.b.c("network interceptor ");
                c7.append(this.f2184a.get(this.e - 1));
                c7.append(" must call proceed() exactly once");
                throw new IllegalStateException(c7.toString());
            }
            List<r> list = this.f2184a;
            int i6 = this.e;
            f fVar2 = new f(list, fVar, cVar, cVar2, i6 + 1, xVar, this.f2189g, this.f2190h, this.f2191i, this.f2192j, this.f2193k);
            r rVar = list.get(i6);
            b0 a6 = rVar.a(fVar2);
            if (cVar != null && this.e + 1 < this.f2184a.size() && fVar2.f2194l != 1) {
                throw new IllegalStateException("network interceptor " + rVar + " must call proceed() exactly once");
            } else if (a6 != null) {
                if (a6.f1550g != null) {
                    return a6;
                }
                throw new IllegalStateException("interceptor " + rVar + " returned a response with no body");
            } else {
                throw new NullPointerException("interceptor " + rVar + " returned null");
            }
        }
        throw new AssertionError();
    }
}
