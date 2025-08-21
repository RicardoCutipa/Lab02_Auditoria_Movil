package o;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import o.m73;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes5.dex */
public final class qp2 extends fi6 {
    public static final b c = new b(null);
    public static final fp4 d = fp4.e.a(HttpConnection.FORM_URL_ENCODED);
    public final List a;
    public final List b;

    /* loaded from: classes5.dex */
    public static final class a {
        public final Charset a;
        public final List b;
        public final List c;

        @JvmOverloads
        public a() {
            this(null, 1, null);
        }

        public final a a(String str, String str2) {
            cr3.f(str, "name");
            cr3.f(str2, "value");
            List list = this.b;
            m73.b bVar = m73.k;
            list.add(m73.b.b(bVar, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.a, 91, null));
            this.c.add(m73.b.b(bVar, str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.a, 91, null));
            return this;
        }

        public final a b(String str, String str2) {
            cr3.f(str, "name");
            cr3.f(str2, "value");
            List list = this.b;
            m73.b bVar = m73.k;
            list.add(m73.b.b(bVar, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, this.a, 83, null));
            this.c.add(m73.b.b(bVar, str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, this.a, 83, null));
            return this;
        }

        public final qp2 c() {
            return new qp2(this.b, this.c);
        }

        public a(Charset charset) {
            this.a = charset;
            this.b = new ArrayList();
            this.c = new ArrayList();
        }

        public /* synthetic */ a(Charset charset, int i, nf1 nf1Var) {
            this((i & 1) != 0 ? null : charset);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    public qp2(List list, List list2) {
        cr3.f(list, "encodedNames");
        cr3.f(list2, "encodedValues");
        this.a = si8.V(list);
        this.b = si8.V(list2);
    }

    public final String a(int i) {
        return (String) this.a.get(i);
    }

    public final String b(int i) {
        return (String) this.b.get(i);
    }

    public final int c() {
        return this.a.size();
    }

    @Override // o.fi6
    public long contentLength() {
        return d(null, true);
    }

    @Override // o.fi6
    public fp4 contentType() {
        return d;
    }

    public final long d(td0 td0Var, boolean z) {
        qd0 A;
        if (z) {
            A = new qd0();
        } else {
            cr3.c(td0Var);
            A = td0Var.A();
        }
        int size = this.a.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (i > 0) {
                A.writeByte(38);
            }
            A.writeUtf8((String) this.a.get(i));
            A.writeByte(61);
            A.writeUtf8((String) this.b.get(i));
            i = i2;
        }
        if (z) {
            long x = A.x();
            A.a();
            return x;
        }
        return 0L;
    }

    @Override // o.fi6
    public void writeTo(td0 td0Var) {
        cr3.f(td0Var, "sink");
        d(td0Var, false);
    }
}
