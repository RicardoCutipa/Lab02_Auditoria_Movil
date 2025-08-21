package o;

import com.google.firebase.perf.FirebasePerformance;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.text.StringsKt__StringsKt;
import o.b23;
import o.cr5;
import o.di6;
import o.gk6;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.TlsVersion;
import okhttp3.internal.cache.DiskLruCache;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class ef0 implements Closeable, Flushable {
    public static final c g = new c(null);
    public final DiskLruCache a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;

    /* loaded from: classes5.dex */
    public static final class a extends hk6 {
        public final DiskLruCache.c a;
        public final String b;
        public final String c;
        public final ud0 d;

        /* renamed from: o.ef0$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0513a extends fq2 {
            public final /* synthetic */ bi7 a;
            public final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0513a(bi7 bi7Var, a aVar) {
                super(bi7Var);
                this.a = bi7Var;
                this.b = aVar;
            }

            @Override // o.fq2, o.bi7, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.b.b().close();
                super.close();
            }
        }

        public a(DiskLruCache.c cVar, String str, String str2) {
            cr3.f(cVar, "snapshot");
            this.a = cVar;
            this.b = str;
            this.c = str2;
            this.d = se5.d(new C0513a(cVar.b(1), this));
        }

        public final DiskLruCache.c b() {
            return this.a;
        }

        @Override // o.hk6
        public long contentLength() {
            String str = this.c;
            if (str == null) {
                return -1L;
            }
            return si8.X(str, -1L);
        }

        @Override // o.hk6
        public fp4 contentType() {
            String str = this.b;
            if (str == null) {
                return null;
            }
            return fp4.e.b(str);
        }

        @Override // o.hk6
        public ud0 source() {
            return this.d;
        }
    }

    /* loaded from: classes5.dex */
    public final class b implements qf0 {
        public final DiskLruCache.Editor a;
        public final zc7 b;
        public final zc7 c;
        public boolean d;
        public final /* synthetic */ ef0 e;

        /* loaded from: classes5.dex */
        public static final class a extends eq2 {
            public final /* synthetic */ ef0 b;
            public final /* synthetic */ b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ef0 ef0Var, b bVar, zc7 zc7Var) {
                super(zc7Var);
                this.b = ef0Var;
                this.c = bVar;
            }

            @Override // o.eq2, o.zc7, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                ef0 ef0Var = this.b;
                b bVar = this.c;
                synchronized (ef0Var) {
                    if (bVar.b()) {
                        return;
                    }
                    bVar.c(true);
                    ef0Var.l(ef0Var.d() + 1);
                    super.close();
                    this.c.a.b();
                }
            }
        }

        public b(ef0 ef0Var, DiskLruCache.Editor editor) {
            cr3.f(ef0Var, "this$0");
            cr3.f(editor, "editor");
            this.e = ef0Var;
            this.a = editor;
            zc7 f = editor.f(1);
            this.b = f;
            this.c = new a(ef0Var, this, f);
        }

        @Override // o.qf0
        public void abort() {
            ef0 ef0Var = this.e;
            synchronized (ef0Var) {
                if (b()) {
                    return;
                }
                c(true);
                ef0Var.k(ef0Var.c() + 1);
                si8.m(this.b);
                try {
                    this.a.a();
                } catch (IOException unused) {
                }
            }
        }

        public final boolean b() {
            return this.d;
        }

        @Override // o.qf0
        public zc7 body() {
            return this.c;
        }

        public final void c(boolean z) {
            this.d = z;
        }
    }

    /* loaded from: classes5.dex */
    public static final class c {
        public c() {
        }

        public final boolean a(gk6 gk6Var) {
            cr3.f(gk6Var, "<this>");
            return d(gk6Var.t()).contains("*");
        }

        public final String b(m73 m73Var) {
            cr3.f(m73Var, "url");
            return ByteString.Companion.d(m73Var.toString()).md5().hex();
        }

        public final int c(ud0 ud0Var) {
            cr3.f(ud0Var, "source");
            try {
                long readDecimalLong = ud0Var.readDecimalLong();
                String readUtf8LineStrict = ud0Var.readUtf8LineStrict();
                if (readDecimalLong >= 0 && readDecimalLong <= 2147483647L && readUtf8LineStrict.length() <= 0) {
                    return (int) readDecimalLong;
                }
                throw new IOException("expected an int but was \"" + readDecimalLong + readUtf8LineStrict + '\"');
            } catch (NumberFormatException e) {
                throw new IOException(e.getMessage());
            }
        }

        public final Set d(b23 b23Var) {
            int size = b23Var.size();
            TreeSet treeSet = null;
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                if (wq7.x("Vary", b23Var.b(i), true)) {
                    String g = b23Var.g(i);
                    if (treeSet == null) {
                        treeSet = new TreeSet(wq7.z(zp7.a));
                    }
                    for (String str : StringsKt__StringsKt.B0(g, new char[]{','}, false, 0, 6, null)) {
                        treeSet.add(StringsKt__StringsKt.a1(str).toString());
                    }
                }
                i = i2;
            }
            if (treeSet == null) {
                return h57.e();
            }
            return treeSet;
        }

        public final b23 e(b23 b23Var, b23 b23Var2) {
            Set d = d(b23Var2);
            if (d.isEmpty()) {
                return si8.b;
            }
            b23.a aVar = new b23.a();
            int size = b23Var.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                String b = b23Var.b(i);
                if (d.contains(b)) {
                    aVar.a(b, b23Var.g(i));
                }
                i = i2;
            }
            return aVar.f();
        }

        public final b23 f(gk6 gk6Var) {
            cr3.f(gk6Var, "<this>");
            gk6 w = gk6Var.w();
            cr3.c(w);
            return e(w.Z().f(), gk6Var.t());
        }

        public final boolean g(gk6 gk6Var, b23 b23Var, di6 di6Var) {
            cr3.f(gk6Var, "cachedResponse");
            cr3.f(b23Var, "cachedRequest");
            cr3.f(di6Var, "newRequest");
            Set<String> d = d(gk6Var.t());
            if ((d instanceof Collection) && d.isEmpty()) {
                return true;
            }
            for (String str : d) {
                if (!cr3.a(b23Var.h(str), di6Var.e(str))) {
                    return false;
                }
            }
            return true;
        }

        public /* synthetic */ c(nf1 nf1Var) {
            this();
        }
    }

    public ef0(File file, long j, ai2 ai2Var) {
        cr3.f(file, "directory");
        cr3.f(ai2Var, "fileSystem");
        this.a = new DiskLruCache(ai2Var, file, 201105, 2, j, yy7.i);
    }

    public final void a(DiskLruCache.Editor editor) {
        if (editor != null) {
            try {
                editor.a();
            } catch (IOException unused) {
            }
        }
    }

    public final gk6 b(di6 di6Var) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        try {
            DiskLruCache.c v = this.a.v(g.b(di6Var.k()));
            if (v == null) {
                return null;
            }
            try {
                d dVar = new d(v.b(0));
                gk6 d2 = dVar.d(v);
                if (!dVar.b(di6Var, d2)) {
                    hk6 a2 = d2.a();
                    if (a2 != null) {
                        si8.m(a2);
                    }
                    return null;
                }
                return d2;
            } catch (IOException unused) {
                si8.m(v);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    public final int c() {
        return this.c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    public final int d() {
        return this.b;
    }

    public final qf0 f(gk6 gk6Var) {
        DiskLruCache.Editor editor;
        cr3.f(gk6Var, "response");
        String h = gk6Var.Z().h();
        if (e73.a.a(gk6Var.Z().h())) {
            try {
                g(gk6Var.Z());
            } catch (IOException unused) {
            }
            return null;
        } else if (!cr3.a(h, FirebasePerformance.HttpMethod.GET)) {
            return null;
        } else {
            c cVar = g;
            if (cVar.a(gk6Var)) {
                return null;
            }
            d dVar = new d(gk6Var);
            try {
                editor = DiskLruCache.u(this.a, cVar.b(gk6Var.Z().k()), 0L, 2, null);
                if (editor == null) {
                    return null;
                }
                try {
                    dVar.f(editor);
                    return new b(this, editor);
                } catch (IOException unused2) {
                    a(editor);
                    return null;
                }
            } catch (IOException unused3) {
                editor = null;
            }
        }
    }

    @Override // java.io.Flushable
    public void flush() {
        this.a.flush();
    }

    public final void g(di6 di6Var) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        this.a.q0(g.b(di6Var.k()));
    }

    public final void k(int i) {
        this.c = i;
    }

    public final void l(int i) {
        this.b = i;
    }

    public final synchronized void m() {
        this.e++;
    }

    public final synchronized void o(sf0 sf0Var) {
        try {
            cr3.f(sf0Var, "cacheStrategy");
            this.f++;
            if (sf0Var.b() != null) {
                this.d++;
            } else if (sf0Var.a() != null) {
                this.e++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void r(gk6 gk6Var, gk6 gk6Var2) {
        DiskLruCache.Editor editor;
        cr3.f(gk6Var, "cached");
        cr3.f(gk6Var2, "network");
        d dVar = new d(gk6Var2);
        hk6 a2 = gk6Var.a();
        if (a2 != null) {
            try {
                editor = ((a) a2).b().a();
                if (editor == null) {
                    return;
                }
                try {
                    dVar.f(editor);
                    editor.b();
                } catch (IOException unused) {
                    a(editor);
                }
            } catch (IOException unused2) {
                editor = null;
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ef0(File file, long j) {
        this(file, j, ai2.b);
        cr3.f(file, "directory");
    }

    /* loaded from: classes5.dex */
    public static final class d {
        public static final a k = new a(null);
        public static final String l;
        public static final String m;
        public final m73 a;
        public final b23 b;
        public final String c;
        public final Protocol d;
        public final int e;
        public final String f;
        public final b23 g;
        public final Handshake h;
        public final long i;
        public final long j;

        /* loaded from: classes5.dex */
        public static final class a {
            public a() {
            }

            public /* synthetic */ a(nf1 nf1Var) {
                this();
            }
        }

        static {
            cr5.a aVar = cr5.a;
            l = cr3.o(aVar.g().g(), "-Sent-Millis");
            m = cr3.o(aVar.g().g(), "-Received-Millis");
        }

        public d(bi7 bi7Var) {
            TlsVersion tlsVersion;
            cr3.f(bi7Var, "rawSource");
            try {
                ud0 d = se5.d(bi7Var);
                String readUtf8LineStrict = d.readUtf8LineStrict();
                m73 f = m73.k.f(readUtf8LineStrict);
                if (f != null) {
                    this.a = f;
                    this.c = d.readUtf8LineStrict();
                    b23.a aVar = new b23.a();
                    int c = ef0.g.c(d);
                    int i = 0;
                    int i2 = 0;
                    while (i2 < c) {
                        i2++;
                        aVar.c(d.readUtf8LineStrict());
                    }
                    this.b = aVar.f();
                    no7 a2 = no7.d.a(d.readUtf8LineStrict());
                    this.d = a2.a;
                    this.e = a2.b;
                    this.f = a2.c;
                    b23.a aVar2 = new b23.a();
                    int c2 = ef0.g.c(d);
                    while (i < c2) {
                        i++;
                        aVar2.c(d.readUtf8LineStrict());
                    }
                    String str = l;
                    String g = aVar2.g(str);
                    String str2 = m;
                    String g2 = aVar2.g(str2);
                    aVar2.i(str);
                    aVar2.i(str2);
                    long j = 0;
                    this.i = g == null ? 0L : Long.parseLong(g);
                    if (g2 != null) {
                        j = Long.parseLong(g2);
                    }
                    this.j = j;
                    this.g = aVar2.f();
                    if (a()) {
                        String readUtf8LineStrict2 = d.readUtf8LineStrict();
                        if (readUtf8LineStrict2.length() <= 0) {
                            oo0 b = oo0.b.b(d.readUtf8LineStrict());
                            List c3 = c(d);
                            List c4 = c(d);
                            if (!d.exhausted()) {
                                tlsVersion = TlsVersion.Companion.a(d.readUtf8LineStrict());
                            } else {
                                tlsVersion = TlsVersion.SSL_3_0;
                            }
                            this.h = Handshake.e.b(tlsVersion, b, c3, c4);
                        } else {
                            throw new IOException("expected \"\" but was \"" + readUtf8LineStrict2 + '\"');
                        }
                    } else {
                        this.h = null;
                    }
                    dd8 dd8Var = dd8.a;
                    bu0.a(bi7Var, null);
                    return;
                }
                IOException iOException = new IOException(cr3.o("Cache corruption for ", readUtf8LineStrict));
                cr5.a.g().k("cache corruption", 5, iOException);
                throw iOException;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    bu0.a(bi7Var, th);
                    throw th2;
                }
            }
        }

        public final boolean a() {
            return cr3.a(this.a.w(), "https");
        }

        public final boolean b(di6 di6Var, gk6 gk6Var) {
            cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
            cr3.f(gk6Var, "response");
            if (cr3.a(this.a, di6Var.k()) && cr3.a(this.c, di6Var.h()) && ef0.g.g(gk6Var, this.b, di6Var)) {
                return true;
            }
            return false;
        }

        public final List c(ud0 ud0Var) {
            int c = ef0.g.c(ud0Var);
            if (c == -1) {
                return vu0.j();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(c);
                int i = 0;
                while (i < c) {
                    i++;
                    String readUtf8LineStrict = ud0Var.readUtf8LineStrict();
                    qd0 qd0Var = new qd0();
                    ByteString a2 = ByteString.Companion.a(readUtf8LineStrict);
                    cr3.c(a2);
                    qd0Var.p0(a2);
                    arrayList.add(certificateFactory.generateCertificate(qd0Var.inputStream()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        public final gk6 d(DiskLruCache.c cVar) {
            cr3.f(cVar, "snapshot");
            String a2 = this.g.a("Content-Type");
            String a3 = this.g.a("Content-Length");
            return new gk6.a().t(new di6.a().t(this.a).j(this.c, null).i(this.b).b()).q(this.d).g(this.e).n(this.f).l(this.g).b(new a(cVar, a2, a3)).j(this.h).u(this.i).r(this.j).c();
        }

        public final void e(td0 td0Var, List list) {
            try {
                td0Var.writeDecimalLong(list.size()).writeByte(10);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    byte[] encoded = ((Certificate) it2.next()).getEncoded();
                    ByteString.a aVar = ByteString.Companion;
                    cr3.e(encoded, "bytes");
                    td0Var.writeUtf8(ByteString.a.h(aVar, encoded, 0, 0, 3, null).base64()).writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        public final void f(DiskLruCache.Editor editor) {
            cr3.f(editor, "editor");
            td0 c = se5.c(editor.f(0));
            try {
                c.writeUtf8(this.a.toString()).writeByte(10);
                c.writeUtf8(this.c).writeByte(10);
                c.writeDecimalLong(this.b.size()).writeByte(10);
                int size = this.b.size();
                int i = 0;
                while (i < size) {
                    int i2 = i + 1;
                    c.writeUtf8(this.b.b(i)).writeUtf8(": ").writeUtf8(this.b.g(i)).writeByte(10);
                    i = i2;
                }
                c.writeUtf8(new no7(this.d, this.e, this.f).toString()).writeByte(10);
                c.writeDecimalLong(this.g.size() + 2).writeByte(10);
                int size2 = this.g.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    c.writeUtf8(this.g.b(i3)).writeUtf8(": ").writeUtf8(this.g.g(i3)).writeByte(10);
                }
                c.writeUtf8(l).writeUtf8(": ").writeDecimalLong(this.i).writeByte(10);
                c.writeUtf8(m).writeUtf8(": ").writeDecimalLong(this.j).writeByte(10);
                if (a()) {
                    c.writeByte(10);
                    Handshake handshake = this.h;
                    cr3.c(handshake);
                    c.writeUtf8(handshake.a().c()).writeByte(10);
                    e(c, this.h.d());
                    e(c, this.h.c());
                    c.writeUtf8(this.h.e().javaName()).writeByte(10);
                }
                dd8 dd8Var = dd8.a;
                bu0.a(c, null);
            } finally {
            }
        }

        public d(gk6 gk6Var) {
            cr3.f(gk6Var, "response");
            this.a = gk6Var.Z().k();
            this.b = ef0.g.f(gk6Var);
            this.c = gk6Var.Z().h();
            this.d = gk6Var.U();
            this.e = gk6Var.f();
            this.f = gk6Var.v();
            this.g = gk6Var.t();
            this.h = gk6Var.k();
            this.i = gk6Var.d0();
            this.j = gk6Var.Y();
        }
    }
}
