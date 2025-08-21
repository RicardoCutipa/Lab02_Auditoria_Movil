package g5;

import g5.p;
import java.io.Closeable;
import javax.annotation.Nullable;
/* compiled from: Response.java */
/* loaded from: classes.dex */
public final class b0 implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final x f1545a;

    /* renamed from: b  reason: collision with root package name */
    public final v f1546b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1547c;

    /* renamed from: d  reason: collision with root package name */
    public final String f1548d;
    @Nullable
    public final o e;

    /* renamed from: f  reason: collision with root package name */
    public final p f1549f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public final d0 f1550g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public final b0 f1551h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public final b0 f1552i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    public final b0 f1553j;

    /* renamed from: k  reason: collision with root package name */
    public final long f1554k;

    /* renamed from: l  reason: collision with root package name */
    public final long f1555l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    public volatile c f1556m;

    public b0(a aVar) {
        this.f1545a = aVar.f1557a;
        this.f1546b = aVar.f1558b;
        this.f1547c = aVar.f1559c;
        this.f1548d = aVar.f1560d;
        this.e = aVar.e;
        p.a aVar2 = aVar.f1561f;
        aVar2.getClass();
        this.f1549f = new p(aVar2);
        this.f1550g = aVar.f1562g;
        this.f1551h = aVar.f1563h;
        this.f1552i = aVar.f1564i;
        this.f1553j = aVar.f1565j;
        this.f1554k = aVar.f1566k;
        this.f1555l = aVar.f1567l;
    }

    public final c a() {
        c cVar = this.f1556m;
        if (cVar == null) {
            c a6 = c.a(this.f1549f);
            this.f1556m = a6;
            return a6;
        }
        return cVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        d0 d0Var = this.f1550g;
        if (d0Var != null) {
            d0Var.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    @Nullable
    public final String m(String str) {
        String c6 = this.f1549f.c(str);
        if (c6 == null) {
            return null;
        }
        return c6;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("Response{protocol=");
        c6.append(this.f1546b);
        c6.append(", code=");
        c6.append(this.f1547c);
        c6.append(", message=");
        c6.append(this.f1548d);
        c6.append(", url=");
        c6.append(this.f1545a.f1758a);
        c6.append('}');
        return c6.toString();
    }

    /* compiled from: Response.java */
    /* loaded from: classes.dex */
    public static class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public x f1557a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public v f1558b;

        /* renamed from: c  reason: collision with root package name */
        public int f1559c;

        /* renamed from: d  reason: collision with root package name */
        public String f1560d;
        @Nullable
        public o e;

        /* renamed from: f  reason: collision with root package name */
        public p.a f1561f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        public d0 f1562g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        public b0 f1563h;
        @Nullable

        /* renamed from: i  reason: collision with root package name */
        public b0 f1564i;
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        public b0 f1565j;

        /* renamed from: k  reason: collision with root package name */
        public long f1566k;

        /* renamed from: l  reason: collision with root package name */
        public long f1567l;

        public a() {
            this.f1559c = -1;
            this.f1561f = new p.a();
        }

        public static void b(String str, b0 b0Var) {
            if (b0Var.f1550g == null) {
                if (b0Var.f1551h == null) {
                    if (b0Var.f1552i == null) {
                        if (b0Var.f1553j == null) {
                            return;
                        }
                        throw new IllegalArgumentException(k3.e.e(str, ".priorResponse != null"));
                    }
                    throw new IllegalArgumentException(k3.e.e(str, ".cacheResponse != null"));
                }
                throw new IllegalArgumentException(k3.e.e(str, ".networkResponse != null"));
            }
            throw new IllegalArgumentException(k3.e.e(str, ".body != null"));
        }

        public final b0 a() {
            if (this.f1557a != null) {
                if (this.f1558b != null) {
                    if (this.f1559c >= 0) {
                        if (this.f1560d != null) {
                            return new b0(this);
                        }
                        throw new IllegalStateException("message == null");
                    }
                    StringBuilder c6 = c.b.c("code < 0: ");
                    c6.append(this.f1559c);
                    throw new IllegalStateException(c6.toString());
                }
                throw new IllegalStateException("protocol == null");
            }
            throw new IllegalStateException("request == null");
        }

        public a(b0 b0Var) {
            this.f1559c = -1;
            this.f1557a = b0Var.f1545a;
            this.f1558b = b0Var.f1546b;
            this.f1559c = b0Var.f1547c;
            this.f1560d = b0Var.f1548d;
            this.e = b0Var.e;
            this.f1561f = b0Var.f1549f.e();
            this.f1562g = b0Var.f1550g;
            this.f1563h = b0Var.f1551h;
            this.f1564i = b0Var.f1552i;
            this.f1565j = b0Var.f1553j;
            this.f1566k = b0Var.f1554k;
            this.f1567l = b0Var.f1555l;
        }
    }
}
