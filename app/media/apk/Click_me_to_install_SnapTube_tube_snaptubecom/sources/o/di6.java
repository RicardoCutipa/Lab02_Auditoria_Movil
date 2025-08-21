package o;

import com.google.firebase.perf.FirebasePerformance;
import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import o.b23;
/* loaded from: classes5.dex */
public final class di6 {
    public final m73 a;
    public final String b;
    public final b23 c;
    public final fi6 d;
    public final Map e;
    public gf0 f;

    public di6(m73 m73Var, String str, b23 b23Var, fi6 fi6Var, Map map) {
        cr3.f(m73Var, "url");
        cr3.f(str, "method");
        cr3.f(b23Var, Format.Fields.HEADERS);
        cr3.f(map, "tags");
        this.a = m73Var;
        this.b = str;
        this.c = b23Var;
        this.d = fi6Var;
        this.e = map;
    }

    public final fi6 a() {
        return this.d;
    }

    public final gf0 b() {
        gf0 gf0Var = this.f;
        if (gf0Var == null) {
            gf0 b = gf0.n.b(this.c);
            this.f = b;
            return b;
        }
        return gf0Var;
    }

    public final Map c() {
        return this.e;
    }

    public final String d(String str) {
        cr3.f(str, "name");
        return this.c.a(str);
    }

    public final List e(String str) {
        cr3.f(str, "name");
        return this.c.h(str);
    }

    public final b23 f() {
        return this.c;
    }

    public final boolean g() {
        return this.a.j();
    }

    public final String h() {
        return this.b;
    }

    public final a i() {
        return new a(this);
    }

    public final Object j(Class cls) {
        cr3.f(cls, "type");
        return cls.cast(this.e.get(cls));
    }

    public final m73 k() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(h());
        sb.append(", url=");
        sb.append(k());
        if (f().size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Object obj : f()) {
                int i2 = i + 1;
                if (i < 0) {
                    vu0.s();
                }
                Pair pair = (Pair) obj;
                String str = (String) pair.component1();
                String str2 = (String) pair.component2();
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i = i2;
            }
            sb.append(']');
        }
        if (!c().isEmpty()) {
            sb.append(", tags=");
            sb.append(c());
        }
        sb.append('}');
        String sb2 = sb.toString();
        cr3.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    /* loaded from: classes5.dex */
    public static class a {
        public m73 a;
        public String b;
        public b23.a c;
        public fi6 d;
        public Map e;

        public a() {
            this.e = new LinkedHashMap();
            this.b = FirebasePerformance.HttpMethod.GET;
            this.c = new b23.a();
        }

        public a a(String str, String str2) {
            cr3.f(str, "name");
            cr3.f(str2, "value");
            e().a(str, str2);
            return this;
        }

        public di6 b() {
            m73 m73Var = this.a;
            if (m73Var != null) {
                return new di6(m73Var, this.b, this.c.f(), this.d, si8.W(this.e));
            }
            throw new IllegalStateException("url == null".toString());
        }

        public a c(gf0 gf0Var) {
            cr3.f(gf0Var, "cacheControl");
            String gf0Var2 = gf0Var.toString();
            if (gf0Var2.length() == 0) {
                return l("Cache-Control");
            }
            return h("Cache-Control", gf0Var2);
        }

        public a d() {
            return j(FirebasePerformance.HttpMethod.GET, null);
        }

        public final b23.a e() {
            return this.c;
        }

        public final Map f() {
            return this.e;
        }

        public a g() {
            return j(FirebasePerformance.HttpMethod.HEAD, null);
        }

        public a h(String str, String str2) {
            cr3.f(str, "name");
            cr3.f(str2, "value");
            e().j(str, str2);
            return this;
        }

        public a i(b23 b23Var) {
            cr3.f(b23Var, Format.Fields.HEADERS);
            n(b23Var.d());
            return this;
        }

        public a j(String str, fi6 fi6Var) {
            cr3.f(str, "method");
            if (str.length() > 0) {
                if (fi6Var == null) {
                    if (!(!e73.e(str))) {
                        throw new IllegalArgumentException(("method " + str + " must have a request body.").toString());
                    }
                } else if (!e73.b(str)) {
                    throw new IllegalArgumentException(("method " + str + " must not have a request body.").toString());
                }
                o(str);
                m(fi6Var);
                return this;
            }
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }

        public a k(fi6 fi6Var) {
            cr3.f(fi6Var, "body");
            return j(FirebasePerformance.HttpMethod.POST, fi6Var);
        }

        public a l(String str) {
            cr3.f(str, "name");
            e().i(str);
            return this;
        }

        public final void m(fi6 fi6Var) {
            this.d = fi6Var;
        }

        public final void n(b23.a aVar) {
            cr3.f(aVar, "<set-?>");
            this.c = aVar;
        }

        public final void o(String str) {
            cr3.f(str, "<set-?>");
            this.b = str;
        }

        public final void p(Map map) {
            cr3.f(map, "<set-?>");
            this.e = map;
        }

        public final void q(m73 m73Var) {
            this.a = m73Var;
        }

        public a r(Class cls, Object obj) {
            cr3.f(cls, "type");
            if (obj == null) {
                f().remove(cls);
            } else {
                if (f().isEmpty()) {
                    p(new LinkedHashMap());
                }
                Map f = f();
                Object cast = cls.cast(obj);
                cr3.c(cast);
                f.put(cls, cast);
            }
            return this;
        }

        public a s(String str) {
            cr3.f(str, "url");
            if (wq7.K(str, "ws:", true)) {
                String substring = str.substring(3);
                cr3.e(substring, "this as java.lang.String).substring(startIndex)");
                str = cr3.o("http:", substring);
            } else if (wq7.K(str, "wss:", true)) {
                String substring2 = str.substring(4);
                cr3.e(substring2, "this as java.lang.String).substring(startIndex)");
                str = cr3.o("https:", substring2);
            }
            return t(m73.k.d(str));
        }

        public a t(m73 m73Var) {
            cr3.f(m73Var, "url");
            q(m73Var);
            return this;
        }

        public a(di6 di6Var) {
            Map t;
            cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
            this.e = new LinkedHashMap();
            this.a = di6Var.k();
            this.b = di6Var.h();
            this.d = di6Var.a();
            if (di6Var.c().isEmpty()) {
                t = new LinkedHashMap();
            } else {
                t = kotlin.collections.d.t(di6Var.c());
            }
            this.e = t;
            this.c = di6Var.f().d();
        }
    }
}
