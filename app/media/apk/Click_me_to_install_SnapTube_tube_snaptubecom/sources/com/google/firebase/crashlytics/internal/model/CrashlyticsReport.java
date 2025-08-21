package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.b;
import com.google.firebase.crashlytics.internal.model.c;
import com.google.firebase.crashlytics.internal.model.d;
import com.google.firebase.crashlytics.internal.model.e;
import com.google.firebase.crashlytics.internal.model.f;
import com.google.firebase.crashlytics.internal.model.g;
import com.google.firebase.crashlytics.internal.model.h;
import com.google.firebase.crashlytics.internal.model.j;
import com.google.firebase.crashlytics.internal.model.k;
import com.google.firebase.crashlytics.internal.model.l;
import com.google.firebase.crashlytics.internal.model.m;
import com.google.firebase.crashlytics.internal.model.n;
import com.google.firebase.crashlytics.internal.model.o;
import com.google.firebase.crashlytics.internal.model.p;
import com.google.firebase.crashlytics.internal.model.q;
import com.google.firebase.crashlytics.internal.model.r;
import com.google.firebase.crashlytics.internal.model.s;
import com.google.firebase.crashlytics.internal.model.t;
import com.google.firebase.crashlytics.internal.model.u;
import com.google.firebase.crashlytics.internal.model.v;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.charset.Charset;
import o.xk3;
/* loaded from: classes2.dex */
public abstract class CrashlyticsReport {
    public static final Charset a = Charset.forName("UTF-8");

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Architecture {
        public static final int ARM64 = 9;
        public static final int ARMV6 = 5;
        public static final int ARMV7 = 6;
        public static final int UNKNOWN = 7;
        public static final int X86_32 = 0;
        public static final int X86_64 = 1;
    }

    /* loaded from: classes2.dex */
    public static abstract class a {

        /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static abstract class AbstractC0246a {
            public abstract a a();

            public abstract AbstractC0246a b(int i);

            public abstract AbstractC0246a c(int i);

            public abstract AbstractC0246a d(String str);

            public abstract AbstractC0246a e(long j);

            public abstract AbstractC0246a f(int i);

            public abstract AbstractC0246a g(long j);

            public abstract AbstractC0246a h(long j);

            public abstract AbstractC0246a i(String str);
        }

        public static AbstractC0246a a() {
            return new c.b();
        }

        public abstract int b();

        public abstract int c();

        public abstract String d();

        public abstract long e();

        public abstract int f();

        public abstract long g();

        public abstract long h();

        public abstract String i();
    }

    /* loaded from: classes2.dex */
    public static abstract class b {
        public abstract CrashlyticsReport a();

        public abstract b b(String str);

        public abstract b c(String str);

        public abstract b d(String str);

        public abstract b e(String str);

        public abstract b f(d dVar);

        public abstract b g(int i);

        public abstract b h(String str);

        public abstract b i(e eVar);
    }

    /* loaded from: classes2.dex */
    public static abstract class c {

        /* loaded from: classes2.dex */
        public static abstract class a {
            public abstract c a();

            public abstract a b(String str);

            public abstract a c(String str);
        }

        public static a a() {
            return new d.b();
        }

        public abstract String b();

        public abstract String c();
    }

    /* loaded from: classes2.dex */
    public static abstract class d {

        /* loaded from: classes2.dex */
        public static abstract class a {
            public abstract d a();

            public abstract a b(xk3 xk3Var);

            public abstract a c(String str);
        }

        /* loaded from: classes2.dex */
        public static abstract class b {

            /* loaded from: classes2.dex */
            public static abstract class a {
                public abstract b a();

                public abstract a b(byte[] bArr);

                public abstract a c(String str);
            }

            public static a a() {
                return new f.b();
            }

            public abstract byte[] b();

            public abstract String c();
        }

        public static a a() {
            return new e.b();
        }

        public abstract xk3 b();

        public abstract String c();
    }

    /* loaded from: classes2.dex */
    public static abstract class e {

        /* loaded from: classes2.dex */
        public static abstract class a {

            /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            public static abstract class AbstractC0247a {
                public abstract a a();

                public abstract AbstractC0247a b(String str);

                public abstract AbstractC0247a c(String str);

                public abstract AbstractC0247a d(String str);

                public abstract AbstractC0247a e(String str);

                public abstract AbstractC0247a f(String str);

                public abstract AbstractC0247a g(String str);
            }

            /* loaded from: classes2.dex */
            public static abstract class b {
                public abstract String a();
            }

            public static AbstractC0247a a() {
                return new h.b();
            }

            public abstract String b();

            public abstract String c();

            public abstract String d();

            public abstract String e();

            public abstract String f();

            public abstract b g();

            public abstract String h();
        }

        /* loaded from: classes2.dex */
        public static abstract class b {
            public abstract e a();

            public abstract b b(a aVar);

            public abstract b c(boolean z);

            public abstract b d(c cVar);

            public abstract b e(Long l);

            public abstract b f(xk3 xk3Var);

            public abstract b g(String str);

            public abstract b h(int i);

            public abstract b i(String str);

            public b j(byte[] bArr) {
                return i(new String(bArr, CrashlyticsReport.a));
            }

            public abstract b k(AbstractC0260e abstractC0260e);

            public abstract b l(long j);

            public abstract b m(f fVar);
        }

        /* loaded from: classes2.dex */
        public static abstract class c {

            /* loaded from: classes2.dex */
            public static abstract class a {
                public abstract c a();

                public abstract a b(int i);

                public abstract a c(int i);

                public abstract a d(long j);

                public abstract a e(String str);

                public abstract a f(String str);

                public abstract a g(String str);

                public abstract a h(long j);

                public abstract a i(boolean z);

                public abstract a j(int i);
            }

            public static a a() {
                return new j.b();
            }

            public abstract int b();

            public abstract int c();

            public abstract long d();

            public abstract String e();

            public abstract String f();

            public abstract String g();

            public abstract long h();

            public abstract int i();

            public abstract boolean j();
        }

        /* loaded from: classes2.dex */
        public static abstract class d {

            /* loaded from: classes2.dex */
            public static abstract class a {

                /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$a  reason: collision with other inner class name */
                /* loaded from: classes2.dex */
                public static abstract class AbstractC0248a {
                    public abstract a a();

                    public abstract AbstractC0248a b(Boolean bool);

                    public abstract AbstractC0248a c(xk3 xk3Var);

                    public abstract AbstractC0248a d(b bVar);

                    public abstract AbstractC0248a e(xk3 xk3Var);

                    public abstract AbstractC0248a f(int i);
                }

                /* loaded from: classes2.dex */
                public static abstract class b {

                    /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$a  reason: collision with other inner class name */
                    /* loaded from: classes2.dex */
                    public static abstract class AbstractC0249a {

                        /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$a$a  reason: collision with other inner class name */
                        /* loaded from: classes2.dex */
                        public static abstract class AbstractC0250a {
                            public abstract AbstractC0249a a();

                            public abstract AbstractC0250a b(long j);

                            public abstract AbstractC0250a c(String str);

                            public abstract AbstractC0250a d(long j);

                            public abstract AbstractC0250a e(String str);

                            public AbstractC0250a f(byte[] bArr) {
                                return e(new String(bArr, CrashlyticsReport.a));
                            }
                        }

                        public static AbstractC0250a a() {
                            return new n.b();
                        }

                        public abstract long b();

                        public abstract String c();

                        public abstract long d();

                        public abstract String e();

                        public byte[] f() {
                            String e = e();
                            if (e != null) {
                                return e.getBytes(CrashlyticsReport.a);
                            }
                            return null;
                        }
                    }

                    /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$b  reason: collision with other inner class name */
                    /* loaded from: classes2.dex */
                    public static abstract class AbstractC0251b {
                        public abstract b a();

                        public abstract AbstractC0251b b(a aVar);

                        public abstract AbstractC0251b c(xk3 xk3Var);

                        public abstract AbstractC0251b d(c cVar);

                        public abstract AbstractC0251b e(AbstractC0253d abstractC0253d);

                        public abstract AbstractC0251b f(xk3 xk3Var);
                    }

                    /* loaded from: classes2.dex */
                    public static abstract class c {

                        /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$c$a  reason: collision with other inner class name */
                        /* loaded from: classes2.dex */
                        public static abstract class AbstractC0252a {
                            public abstract c a();

                            public abstract AbstractC0252a b(c cVar);

                            public abstract AbstractC0252a c(xk3 xk3Var);

                            public abstract AbstractC0252a d(int i);

                            public abstract AbstractC0252a e(String str);

                            public abstract AbstractC0252a f(String str);
                        }

                        public static AbstractC0252a a() {
                            return new o.b();
                        }

                        public abstract c b();

                        public abstract xk3 c();

                        public abstract int d();

                        public abstract String e();

                        public abstract String f();
                    }

                    /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$d  reason: collision with other inner class name */
                    /* loaded from: classes2.dex */
                    public static abstract class AbstractC0253d {

                        /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$d$a  reason: collision with other inner class name */
                        /* loaded from: classes2.dex */
                        public static abstract class AbstractC0254a {
                            public abstract AbstractC0253d a();

                            public abstract AbstractC0254a b(long j);

                            public abstract AbstractC0254a c(String str);

                            public abstract AbstractC0254a d(String str);
                        }

                        public static AbstractC0254a a() {
                            return new p.b();
                        }

                        public abstract long b();

                        public abstract String c();

                        public abstract String d();
                    }

                    /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$e  reason: collision with other inner class name */
                    /* loaded from: classes2.dex */
                    public static abstract class AbstractC0255e {

                        /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$e$a  reason: collision with other inner class name */
                        /* loaded from: classes2.dex */
                        public static abstract class AbstractC0256a {
                            public abstract AbstractC0255e a();

                            public abstract AbstractC0256a b(xk3 xk3Var);

                            public abstract AbstractC0256a c(int i);

                            public abstract AbstractC0256a d(String str);
                        }

                        /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$e$b  reason: collision with other inner class name */
                        /* loaded from: classes2.dex */
                        public static abstract class AbstractC0257b {

                            /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$e$b$a  reason: collision with other inner class name */
                            /* loaded from: classes2.dex */
                            public static abstract class AbstractC0258a {
                                public abstract AbstractC0257b a();

                                public abstract AbstractC0258a b(String str);

                                public abstract AbstractC0258a c(int i);

                                public abstract AbstractC0258a d(long j);

                                public abstract AbstractC0258a e(long j);

                                public abstract AbstractC0258a f(String str);
                            }

                            public static AbstractC0258a a() {
                                return new r.b();
                            }

                            public abstract String b();

                            public abstract int c();

                            public abstract long d();

                            public abstract long e();

                            public abstract String f();
                        }

                        public static AbstractC0256a a() {
                            return new q.b();
                        }

                        public abstract xk3 b();

                        public abstract int c();

                        public abstract String d();
                    }

                    public static AbstractC0251b a() {
                        return new m.b();
                    }

                    public abstract a b();

                    public abstract xk3 c();

                    public abstract c d();

                    public abstract AbstractC0253d e();

                    public abstract xk3 f();
                }

                public static AbstractC0248a a() {
                    return new l.b();
                }

                public abstract Boolean b();

                public abstract xk3 c();

                public abstract b d();

                public abstract xk3 e();

                public abstract int f();

                public abstract AbstractC0248a g();
            }

            /* loaded from: classes2.dex */
            public static abstract class b {
                public abstract d a();

                public abstract b b(a aVar);

                public abstract b c(c cVar);

                public abstract b d(AbstractC0259d abstractC0259d);

                public abstract b e(long j);

                public abstract b f(String str);
            }

            /* loaded from: classes2.dex */
            public static abstract class c {

                /* loaded from: classes2.dex */
                public static abstract class a {
                    public abstract c a();

                    public abstract a b(Double d);

                    public abstract a c(int i);

                    public abstract a d(long j);

                    public abstract a e(int i);

                    public abstract a f(boolean z);

                    public abstract a g(long j);
                }

                public static a a() {
                    return new s.b();
                }

                public abstract Double b();

                public abstract int c();

                public abstract long d();

                public abstract int e();

                public abstract long f();

                public abstract boolean g();
            }

            /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$d  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            public static abstract class AbstractC0259d {

                /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$d$a */
                /* loaded from: classes2.dex */
                public static abstract class a {
                    public abstract AbstractC0259d a();

                    public abstract a b(String str);
                }

                public static a a() {
                    return new t.b();
                }

                public abstract String b();
            }

            public static b a() {
                return new k.b();
            }

            public abstract a b();

            public abstract c c();

            public abstract AbstractC0259d d();

            public abstract long e();

            public abstract String f();

            public abstract b g();
        }

        /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$e  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static abstract class AbstractC0260e {

            /* renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$e$a */
            /* loaded from: classes2.dex */
            public static abstract class a {
                public abstract AbstractC0260e a();

                public abstract a b(String str);

                public abstract a c(boolean z);

                public abstract a d(int i);

                public abstract a e(String str);
            }

            public static a a() {
                return new u.b();
            }

            public abstract String b();

            public abstract int c();

            public abstract String d();

            public abstract boolean e();
        }

        /* loaded from: classes2.dex */
        public static abstract class f {

            /* loaded from: classes2.dex */
            public static abstract class a {
                public abstract f a();

                public abstract a b(String str);
            }

            public static a a() {
                return new v.b();
            }

            public abstract String b();
        }

        public static b a() {
            return new g.b().c(false);
        }

        public abstract a b();

        public abstract c c();

        public abstract Long d();

        public abstract xk3 e();

        public abstract String f();

        public abstract int g();

        public abstract String h();

        public byte[] i() {
            return h().getBytes(CrashlyticsReport.a);
        }

        public abstract AbstractC0260e j();

        public abstract long k();

        public abstract f l();

        public abstract boolean m();

        public abstract b n();

        public e o(xk3 xk3Var) {
            return n().f(xk3Var).a();
        }

        public e p(long j, boolean z, String str) {
            b n = n();
            n.e(Long.valueOf(j));
            n.c(z);
            if (str != null) {
                n.m(f.a().b(str).a());
            }
            return n.a();
        }
    }

    public static b b() {
        return new b.C0262b();
    }

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public abstract d g();

    public abstract int h();

    public abstract String i();

    public abstract e j();

    public abstract b k();

    public CrashlyticsReport l(xk3 xk3Var) {
        if (j() != null) {
            return k().i(j().o(xk3Var)).a();
        }
        throw new IllegalStateException("Reports without sessions cannot have events added to them.");
    }

    public CrashlyticsReport m(d dVar) {
        return k().i(null).f(dVar).a();
    }

    public CrashlyticsReport n(long j, boolean z, String str) {
        b k = k();
        if (j() != null) {
            k.i(j().p(j, z, str));
        }
        return k.a();
    }
}
