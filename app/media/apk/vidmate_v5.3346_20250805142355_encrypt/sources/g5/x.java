package g5;

import g5.p;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;
/* compiled from: Request.java */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a  reason: collision with root package name */
    public final q f1758a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1759b;

    /* renamed from: c  reason: collision with root package name */
    public final p f1760c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final a0 f1761d;
    public final Map<Class<?>, Object> e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public volatile c f1762f;

    public x(a aVar) {
        Map<Class<?>, Object> unmodifiableMap;
        this.f1758a = aVar.f1763a;
        this.f1759b = aVar.f1764b;
        p.a aVar2 = aVar.f1765c;
        aVar2.getClass();
        this.f1760c = new p(aVar2);
        this.f1761d = aVar.f1766d;
        Map<Class<?>, Object> map = aVar.e;
        byte[] bArr = h5.c.f1847a;
        if (map.isEmpty()) {
            unmodifiableMap = Collections.emptyMap();
        } else {
            unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        this.e = unmodifiableMap;
    }

    @Nullable
    public final String a(String str) {
        return this.f1760c.c(str);
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("Request{method=");
        c6.append(this.f1759b);
        c6.append(", url=");
        c6.append(this.f1758a);
        c6.append(", tags=");
        c6.append(this.e);
        c6.append('}');
        return c6.toString();
    }

    /* compiled from: Request.java */
    /* loaded from: classes.dex */
    public static class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public q f1763a;

        /* renamed from: b  reason: collision with root package name */
        public String f1764b;

        /* renamed from: c  reason: collision with root package name */
        public p.a f1765c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public a0 f1766d;
        public Map<Class<?>, Object> e;

        public a() {
            this.e = Collections.emptyMap();
            this.f1764b = "GET";
            this.f1765c = new p.a();
        }

        public final x a() {
            if (this.f1763a != null) {
                return new x(this);
            }
            throw new IllegalStateException("url == null");
        }

        public final void b(String str, @Nullable a0 a0Var) {
            boolean z5;
            if (str != null) {
                if (str.length() != 0) {
                    if (a0Var != null && !u1.a.v(str)) {
                        throw new IllegalArgumentException(c.b.b("method ", str, " must not have a request body."));
                    }
                    if (a0Var == null) {
                        if (!str.equals("POST") && !str.equals("PUT") && !str.equals("PATCH") && !str.equals("PROPPATCH") && !str.equals("REPORT")) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (z5) {
                            throw new IllegalArgumentException(c.b.b("method ", str, " must have a request body."));
                        }
                    }
                    this.f1764b = str;
                    this.f1766d = a0Var;
                    return;
                }
                throw new IllegalArgumentException("method.length() == 0");
            }
            throw new NullPointerException("method == null");
        }

        public final void c(String str) {
            this.f1765c.b(str);
        }

        public a(x xVar) {
            Map<Class<?>, Object> linkedHashMap;
            this.e = Collections.emptyMap();
            this.f1763a = xVar.f1758a;
            this.f1764b = xVar.f1759b;
            this.f1766d = xVar.f1761d;
            if (xVar.e.isEmpty()) {
                linkedHashMap = Collections.emptyMap();
            } else {
                linkedHashMap = new LinkedHashMap<>(xVar.e);
            }
            this.e = linkedHashMap;
            this.f1765c = xVar.f1760c.e();
        }
    }
}
