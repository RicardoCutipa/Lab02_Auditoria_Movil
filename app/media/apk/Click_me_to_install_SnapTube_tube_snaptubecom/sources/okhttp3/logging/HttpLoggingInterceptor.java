package okhttp3.logging;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.a13;
import o.b23;
import o.bi8;
import o.bu0;
import o.cr3;
import o.cr5;
import o.d73;
import o.di6;
import o.fi6;
import o.fp4;
import o.gk6;
import o.h57;
import o.hk6;
import o.iq3;
import o.n21;
import o.nf1;
import o.qd0;
import o.ud0;
import o.wq7;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes5.dex */
public final class HttpLoggingInterceptor implements iq3 {
    public final a a;
    public volatile Set b;
    public volatile Level c;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/logging/HttpLoggingInterceptor$Level;", "", "(Ljava/lang/String;I)V", "NONE", "BASIC", "HEADERS", "BODY", "okhttp-logging-interceptor"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* loaded from: classes5.dex */
    public interface a {
        public static final C0585a a = C0585a.a;
        public static final a b = new C0585a.C0586a();

        /* renamed from: okhttp3.logging.HttpLoggingInterceptor$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0585a {
            public static final /* synthetic */ C0585a a = new C0585a();

            /* renamed from: okhttp3.logging.HttpLoggingInterceptor$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes5.dex */
            public static final class C0586a implements a {
                @Override // okhttp3.logging.HttpLoggingInterceptor.a
                public void log(String str) {
                    cr3.f(str, "message");
                    cr5.l(cr5.a.g(), str, 0, null, 6, null);
                }
            }
        }

        void log(String str);
    }

    @JvmOverloads
    public HttpLoggingInterceptor() {
        this(null, 1, null);
    }

    public final boolean a(b23 b23Var) {
        String a2 = b23Var.a(HttpConnection.CONTENT_ENCODING);
        if (a2 == null || wq7.x(a2, "identity", true) || wq7.x(a2, "gzip", true)) {
            return false;
        }
        return true;
    }

    public final void b(Level level) {
        cr3.f(level, "<set-?>");
        this.c = level;
    }

    public final void c(b23 b23Var, int i) {
        String g;
        if (this.b.contains(b23Var.b(i))) {
            g = "██";
        } else {
            g = b23Var.g(i);
        }
        a aVar = this.a;
        aVar.log(b23Var.b(i) + ": " + g);
    }

    public final HttpLoggingInterceptor d(Level level) {
        cr3.f(level, "level");
        b(level);
        return this;
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        boolean z;
        boolean z2;
        String str;
        String str2;
        String str3;
        char c;
        String sb;
        String str4;
        Charset charset;
        Long l;
        Charset d;
        Charset d2;
        cr3.f(aVar, "chain");
        Level level = this.c;
        di6 request = aVar.request();
        if (level == Level.NONE) {
            return aVar.a(request);
        }
        if (level == Level.BODY) {
            z = true;
        } else {
            z = false;
        }
        if (!z && level != Level.HEADERS) {
            z2 = false;
        } else {
            z2 = true;
        }
        fi6 a2 = request.a();
        n21 connection = aVar.connection();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--> ");
        sb2.append(request.h());
        sb2.append(' ');
        sb2.append(request.k());
        if (connection == null) {
            str = "";
        } else {
            str = cr3.o(" ", connection.protocol());
        }
        sb2.append(str);
        String sb3 = sb2.toString();
        if (!z2 && a2 != 0) {
            sb3 = sb3 + " (" + a2.contentLength() + "-byte body)";
        }
        this.a.log(sb3);
        if (z2) {
            b23 f = request.f();
            if (a2 != null) {
                fp4 contentType = a2.contentType();
                if (contentType != null && f.a("Content-Type") == null) {
                    this.a.log(cr3.o("Content-Type: ", contentType));
                }
                if (a2.contentLength() != -1 && f.a("Content-Length") == null) {
                    this.a.log(cr3.o("Content-Length: ", Long.valueOf(a2.contentLength())));
                }
            }
            int size = f.size();
            for (int i = 0; i < size; i++) {
                c(f, i);
            }
            if (z && a2 != null) {
                if (a(request.f())) {
                    this.a.log("--> END " + request.h() + " (encoded body omitted)");
                } else if (a2.isDuplex()) {
                    this.a.log("--> END " + request.h() + " (duplex request body omitted)");
                } else if (a2.isOneShot()) {
                    this.a.log("--> END " + request.h() + " (one-shot body omitted)");
                } else {
                    qd0 qd0Var = new qd0();
                    a2.writeTo(qd0Var);
                    fp4 contentType2 = a2.contentType();
                    if (contentType2 == null) {
                        d2 = null;
                    } else {
                        d2 = contentType2.d(StandardCharsets.UTF_8);
                    }
                    if (d2 == null) {
                        d2 = StandardCharsets.UTF_8;
                        cr3.e(d2, "UTF_8");
                    }
                    this.a.log("");
                    if (bi8.a(qd0Var)) {
                        this.a.log(qd0Var.readString(d2));
                        this.a.log("--> END " + request.h() + " (" + a2.contentLength() + "-byte body)");
                    } else {
                        this.a.log("--> END " + request.h() + " (binary " + a2.contentLength() + "-byte body omitted)");
                    }
                }
            } else {
                this.a.log(cr3.o("--> END ", request.h()));
            }
        }
        long nanoTime = System.nanoTime();
        try {
            gk6 a3 = aVar.a(request);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime);
            hk6 a4 = a3.a();
            cr3.c(a4);
            long contentLength = a4.contentLength();
            if (contentLength != -1) {
                str2 = contentLength + "-byte";
            } else {
                str2 = "unknown-length";
            }
            a aVar2 = this.a;
            StringBuilder sb4 = new StringBuilder();
            sb4.append("<-- ");
            sb4.append(a3.f());
            if (a3.v().length() == 0) {
                str3 = "-byte body omitted)";
                sb = "";
                c = ' ';
            } else {
                String v = a3.v();
                StringBuilder sb5 = new StringBuilder();
                str3 = "-byte body omitted)";
                c = ' ';
                sb5.append(' ');
                sb5.append(v);
                sb = sb5.toString();
            }
            sb4.append(sb);
            sb4.append(c);
            sb4.append(a3.Z().k());
            sb4.append(" (");
            sb4.append(millis);
            sb4.append("ms");
            if (z2) {
                str4 = "";
            } else {
                str4 = ", " + str2 + " body";
            }
            sb4.append(str4);
            sb4.append(')');
            aVar2.log(sb4.toString());
            if (z2) {
                b23 t = a3.t();
                int size2 = t.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    c(t, i2);
                }
                if (z && d73.b(a3)) {
                    if (a(a3.t())) {
                        this.a.log("<-- END HTTP (encoded body omitted)");
                    } else {
                        ud0 source = a4.source();
                        source.request(Long.MAX_VALUE);
                        qd0 A = source.A();
                        if (wq7.x("gzip", t.a(HttpConnection.CONTENT_ENCODING), true)) {
                            l = Long.valueOf(A.x());
                            a13 a13Var = new a13(A.clone());
                            try {
                                A = new qd0();
                                A.O(a13Var);
                                charset = null;
                                bu0.a(a13Var, null);
                            } finally {
                            }
                        } else {
                            charset = null;
                            l = null;
                        }
                        fp4 contentType3 = a4.contentType();
                        if (contentType3 == null) {
                            d = charset;
                        } else {
                            d = contentType3.d(StandardCharsets.UTF_8);
                        }
                        if (d == null) {
                            d = StandardCharsets.UTF_8;
                            cr3.e(d, "UTF_8");
                        }
                        if (!bi8.a(A)) {
                            this.a.log("");
                            this.a.log("<-- END HTTP (binary " + A.x() + str3);
                            return a3;
                        }
                        if (contentLength != 0) {
                            this.a.log("");
                            this.a.log(A.clone().readString(d));
                        }
                        if (l != null) {
                            this.a.log("<-- END HTTP (" + A.x() + "-byte, " + l + "-gzipped-byte body)");
                        } else {
                            this.a.log("<-- END HTTP (" + A.x() + "-byte body)");
                        }
                    }
                } else {
                    this.a.log("<-- END HTTP");
                }
            }
            return a3;
        } catch (Exception e) {
            this.a.log(cr3.o("<-- HTTP FAILED: ", e));
            throw e;
        }
    }

    public HttpLoggingInterceptor(a aVar) {
        cr3.f(aVar, "logger");
        this.a = aVar;
        this.b = h57.e();
        this.c = Level.NONE;
    }

    public /* synthetic */ HttpLoggingInterceptor(a aVar, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? a.b : aVar);
    }
}
