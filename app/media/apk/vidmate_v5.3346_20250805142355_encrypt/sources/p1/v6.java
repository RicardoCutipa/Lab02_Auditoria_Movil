package p1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import n1.q0;
import n1.s0;
import n1.s8;
import n1.t0;
import n1.u0;
import n1.y0;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class v6 implements y4 {

    /* renamed from: x  reason: collision with root package name */
    public static volatile v6 f3986x;

    /* renamed from: a  reason: collision with root package name */
    public h4 f3987a;

    /* renamed from: b  reason: collision with root package name */
    public r3 f3988b;

    /* renamed from: c  reason: collision with root package name */
    public d f3989c;

    /* renamed from: d  reason: collision with root package name */
    public u3 f3990d;
    public s6 e;

    /* renamed from: f  reason: collision with root package name */
    public f7 f3991f;

    /* renamed from: g  reason: collision with root package name */
    public final z6 f3992g;

    /* renamed from: h  reason: collision with root package name */
    public x5 f3993h;

    /* renamed from: i  reason: collision with root package name */
    public final m4 f3994i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3995j = false;

    /* renamed from: k  reason: collision with root package name */
    public boolean f3996k;

    /* renamed from: l  reason: collision with root package name */
    public long f3997l;

    /* renamed from: m  reason: collision with root package name */
    public ArrayList f3998m;

    /* renamed from: n  reason: collision with root package name */
    public int f3999n;

    /* renamed from: o  reason: collision with root package name */
    public int f4000o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f4001p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f4002q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f4003r;

    /* renamed from: s  reason: collision with root package name */
    public FileLock f4004s;

    /* renamed from: t  reason: collision with root package name */
    public FileChannel f4005t;

    /* renamed from: u  reason: collision with root package name */
    public ArrayList f4006u;

    /* renamed from: v  reason: collision with root package name */
    public ArrayList f4007v;

    /* renamed from: w  reason: collision with root package name */
    public long f4008w;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public n1.u0 f4009a;

        /* renamed from: b  reason: collision with root package name */
        public ArrayList f4010b;

        /* renamed from: c  reason: collision with root package name */
        public ArrayList f4011c;

        /* renamed from: d  reason: collision with root package name */
        public long f4012d;

        public final void a(n1.u0 u0Var) {
            this.f4009a = u0Var;
        }

        public final boolean b(long j6, n1.q0 q0Var) {
            if (this.f4011c == null) {
                this.f4011c = new ArrayList();
            }
            if (this.f4010b == null) {
                this.f4010b = new ArrayList();
            }
            if (this.f4011c.size() > 0 && ((((n1.q0) this.f4011c.get(0)).H() / 1000) / 60) / 60 != ((q0Var.H() / 1000) / 60) / 60) {
                return false;
            }
            long d2 = this.f4012d + q0Var.d();
            if (d2 >= Math.max(0, m.f3726i.a(null).intValue())) {
                return false;
            }
            this.f4012d = d2;
            this.f4011c.add(q0Var);
            this.f4010b.add(Long.valueOf(j6));
            if (this.f4011c.size() >= Math.max(1, m.f3728j.a(null).intValue())) {
                return false;
            }
            return true;
        }
    }

    public v6(a2.c cVar) {
        m4 a6 = m4.a((Context) cVar.f98b, null, null);
        this.f3994i = a6;
        this.f4008w = -1L;
        z6 z6Var = new z6(this);
        z6Var.t();
        this.f3992g = z6Var;
        r3 r3Var = new r3(this);
        r3Var.t();
        this.f3988b = r3Var;
        h4 h4Var = new h4(this);
        h4Var.t();
        this.f3987a = h4Var;
        a6.i().a(new r0.e(this, cVar, 6));
    }

    public static v6 a(Context context) {
        a1.n.g(context);
        a1.n.g(context.getApplicationContext());
        if (f3986x == null) {
            synchronized (v6.class) {
                if (f3986x == null) {
                    f3986x = new v6(new a2.c(context, 1));
                }
            }
        }
        return f3986x;
    }

    public static void d(q0.a aVar, int i6, String str) {
        List<n1.s0> n6 = aVar.n();
        for (int i7 = 0; i7 < n6.size(); i7++) {
            if ("_err".equals(n6.get(i7).B())) {
                return;
            }
        }
        s0.a O = n1.s0.O();
        O.p("_err");
        O.o(Long.valueOf(i6).longValue());
        n1.s0 s0Var = (n1.s0) O.m();
        s0.a O2 = n1.s0.O();
        O2.p("_ev");
        O2.q(str);
        n1.s0 s0Var2 = (n1.s0) O2.m();
        if (aVar.f2875c) {
            aVar.k();
            aVar.f2875c = false;
        }
        n1.q0.C((n1.q0) aVar.f2874b, s0Var);
        if (aVar.f2875c) {
            aVar.k();
            aVar.f2875c = false;
        }
        n1.q0.C((n1.q0) aVar.f2874b, s0Var2);
    }

    public static void e(q0.a aVar, String str) {
        List<n1.s0> n6 = aVar.n();
        for (int i6 = 0; i6 < n6.size(); i6++) {
            if (str.equals(n6.get(i6).B())) {
                aVar.q(i6);
                return;
            }
        }
    }

    public static void f(u0.a aVar) {
        if (aVar.f2875c) {
            aVar.k();
            aVar.f2875c = false;
        }
        n1.u0.k0((n1.u0) aVar.f2874b, Long.MAX_VALUE);
        if (aVar.f2875c) {
            aVar.k();
            aVar.f2875c = false;
        }
        n1.u0.z0((n1.u0) aVar.f2874b, Long.MIN_VALUE);
        for (int i6 = 0; i6 < ((n1.u0) aVar.f2874b).C0(); i6++) {
            n1.q0 u5 = ((n1.u0) aVar.f2874b).u(i6);
            if (u5.H() < ((n1.u0) aVar.f2874b).c1()) {
                long H = u5.H();
                if (aVar.f2875c) {
                    aVar.k();
                    aVar.f2875c = false;
                }
                n1.u0.k0((n1.u0) aVar.f2874b, H);
            }
            if (u5.H() > ((n1.u0) aVar.f2874b).i1()) {
                long H2 = u5.H();
                if (aVar.f2875c) {
                    aVar.k();
                    aVar.f2875c = false;
                }
                n1.u0.z0((n1.u0) aVar.f2874b, H2);
            }
        }
    }

    public static void w(w6 w6Var) {
        if (w6Var != null) {
            if (w6Var.f4046d) {
                return;
            }
            String valueOf = String.valueOf(w6Var.getClass());
            StringBuilder sb = new StringBuilder(valueOf.length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
        throw new IllegalStateException("Upload Component not created");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p1.s3 A(p1.e7 r12) {
        /*
            Method dump skipped, instructions count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.v6.A(p1.e7):p1.s3");
    }

    public final h4 B() {
        w(this.f3987a);
        return this.f3987a;
    }

    public final r3 C() {
        w(this.f3988b);
        return this.f3988b;
    }

    public final d D() {
        w(this.f3989c);
        return this.f3989c;
    }

    public final boolean E(e7 e7Var) {
        if (s8.b() && this.f3994i.f3781g.x(e7Var.f3518a, m.f3739o0)) {
            if (TextUtils.isEmpty(e7Var.f3519b) && TextUtils.isEmpty(e7Var.f3538v) && TextUtils.isEmpty(e7Var.f3534r)) {
                return false;
            }
            return true;
        } else if (TextUtils.isEmpty(e7Var.f3519b) && TextUtils.isEmpty(e7Var.f3534r)) {
            return false;
        } else {
            return true;
        }
    }

    public final z6 F() {
        w(this.f3992g);
        return this.f3992g;
    }

    public final void G() {
        if (this.f3995j) {
            return;
        }
        throw new IllegalStateException("UploadController is not initialized");
    }

    public final void H() {
        boolean z5;
        s3 Z;
        String str;
        String str2;
        boolean z6;
        K();
        G();
        this.f4003r = true;
        try {
            this.f3994i.getClass();
            Boolean bool = this.f3994i.r().f3472f;
            if (bool == null) {
                this.f3994i.k().f3770j.b("Upload data called on the client side before use of service was decided");
            } else if (bool.booleanValue()) {
                this.f3994i.k().f3767g.b("Upload called in the client side when service should be used");
            } else if (this.f3997l > 0) {
                N();
            } else {
                K();
                if (this.f4006u != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    this.f3994i.k().f3775o.b("Uploading requested multiple times");
                } else if (!C().z()) {
                    this.f3994i.k().f3775o.b("Network not connected, ignoring upload request");
                    N();
                } else {
                    this.f3994i.f3788n.getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    int u5 = this.f3994i.f3781g.u(null, m.Q);
                    long longValue = currentTimeMillis - m.f3717d.a(null).longValue();
                    for (int i6 = 0; i6 < u5 && r(longValue); i6++) {
                    }
                    long a6 = this.f3994i.m().f4018f.a();
                    if (a6 != 0) {
                        this.f3994i.k().f3774n.a(Long.valueOf(Math.abs(currentTimeMillis - a6)), "Uploading events. Elapsed time since last upload attempt (ms)");
                    }
                    String z7 = D().z();
                    if (!TextUtils.isEmpty(z7)) {
                        if (this.f4008w == -1) {
                            this.f4008w = D().W();
                        }
                        List<Pair<n1.u0, Long>> G = D().G(z7, this.f3994i.f3781g.u(z7, m.f3722g), Math.max(0, this.f3994i.f3781g.u(z7, m.f3724h)));
                        if (!G.isEmpty()) {
                            Iterator<Pair<n1.u0, Long>> it = G.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    n1.u0 u0Var = (n1.u0) it.next().first;
                                    if (!TextUtils.isEmpty(u0Var.J())) {
                                        str = u0Var.J();
                                        break;
                                    }
                                } else {
                                    str = null;
                                    break;
                                }
                            }
                            if (str != null) {
                                int i7 = 0;
                                while (true) {
                                    if (i7 >= G.size()) {
                                        break;
                                    }
                                    n1.u0 u0Var2 = (n1.u0) G.get(i7).first;
                                    if (!TextUtils.isEmpty(u0Var2.J()) && !u0Var2.J().equals(str)) {
                                        G = G.subList(0, i7);
                                        break;
                                    }
                                    i7++;
                                }
                            }
                            t0.a x5 = n1.t0.x();
                            int size = G.size();
                            ArrayList arrayList = new ArrayList(G.size());
                            boolean equals = "1".equals(this.f3994i.f3781g.f3856d.g(z7, "gaia_collection_enabled"));
                            for (int i8 = 0; i8 < size; i8++) {
                                u0.a t6 = ((n1.u0) G.get(i8).first).t();
                                arrayList.add((Long) G.get(i8).second);
                                this.f3994i.f3781g.A();
                                if (t6.f2875c) {
                                    t6.k();
                                    t6.f2875c = false;
                                }
                                n1.u0.S0((n1.u0) t6.f2874b);
                                if (t6.f2875c) {
                                    t6.k();
                                    t6.f2875c = false;
                                }
                                n1.u0.y((n1.u0) t6.f2874b, currentTimeMillis);
                                this.f3994i.getClass();
                                if (t6.f2875c) {
                                    t6.k();
                                    t6.f2875c = false;
                                }
                                n1.u0.m0((n1.u0) t6.f2874b);
                                if (!equals) {
                                    if (t6.f2875c) {
                                        t6.k();
                                        t6.f2875c = false;
                                    }
                                    n1.u0.O0((n1.u0) t6.f2874b);
                                }
                                if (this.f3994i.f3781g.x(z7, m.Y)) {
                                    long y5 = F().y(((n1.u0) t6.m()).j());
                                    if (t6.f2875c) {
                                        t6.k();
                                        t6.f2875c = false;
                                    }
                                    n1.u0.j1((n1.u0) t6.f2874b, y5);
                                }
                                if (x5.f2875c) {
                                    x5.k();
                                    x5.f2875c = false;
                                }
                                n1.t0.w((n1.t0) x5.f2874b, (n1.u0) t6.m());
                            }
                            if (this.f3994i.k().z(2)) {
                                str2 = F().B((n1.t0) x5.m());
                            } else {
                                str2 = null;
                            }
                            F();
                            byte[] j6 = ((n1.t0) x5.m()).j();
                            String a7 = m.f3742q.a(null);
                            try {
                                URL url = new URL(a7);
                                if (!arrayList.isEmpty()) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                a1.n.b(z6);
                                if (this.f4006u != null) {
                                    this.f3994i.k().f3767g.b("Set uploading progress before finishing the previous upload");
                                } else {
                                    this.f4006u = new ArrayList(arrayList);
                                }
                                this.f3994i.m().f4019g.b(currentTimeMillis);
                                String str3 = "?";
                                if (size > 0) {
                                    str3 = ((n1.t0) x5.f2874b).v().z1();
                                }
                                this.f3994i.k().f3775o.d("Uploading data. app, uncompressed size, data", str3, Integer.valueOf(j6.length), str2);
                                this.f4002q = true;
                                r3 C = C();
                                s.a aVar = new s.a(this, z7);
                                C.n();
                                C.s();
                                C.i().y(new v3(C, z7, url, j6, null, aVar));
                            } catch (MalformedURLException unused) {
                                this.f3994i.k().f3767g.c("Failed to parse upload URL. Not uploading. appId", m3.x(z7), a7);
                            }
                        }
                    } else {
                        this.f4008w = -1L;
                        String D = D().D(currentTimeMillis - m.f3717d.a(null).longValue());
                        if (!TextUtils.isEmpty(D) && (Z = D().Z(D)) != null) {
                            n(Z);
                        }
                    }
                }
            }
        } finally {
            this.f4003r = false;
            s();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I() {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.v6.I():void");
    }

    public final u3 J() {
        u3 u3Var = this.f3990d;
        if (u3Var != null) {
            return u3Var;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final void K() {
        this.f3994i.i().n();
    }

    public final long L() {
        this.f3994i.f3788n.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        w3 m6 = this.f3994i.m();
        m6.s();
        m6.n();
        long a6 = m6.f4022j.a();
        if (a6 == 0) {
            a6 = 1 + m6.p().v0().nextInt(86400000);
            m6.f4022j.b(a6);
        }
        return ((((currentTimeMillis + a6) / 1000) / 60) / 60) / 24;
    }

    public final boolean M() {
        boolean z5;
        K();
        G();
        if (D().X("select count(1) > 0 from raw_events", null) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 || !TextUtils.isEmpty(D().z())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void N() {
        /*
            Method dump skipped, instructions count: 933
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.v6.N():void");
    }

    public final e7 b(String str) {
        String str2;
        s3 Z = D().Z(str);
        if (Z != null && !TextUtils.isEmpty(Z.F())) {
            Boolean t6 = t(Z);
            if (t6 != null && !t6.booleanValue()) {
                this.f3994i.k().f3767g.a(m3.x(str), "App version does not match; dropping. appId");
                return null;
            }
            String s6 = Z.s();
            String F = Z.F();
            long G = Z.G();
            Z.f3907a.i().n();
            String str3 = Z.f3917l;
            Z.f3907a.i().n();
            long j6 = Z.f3918m;
            Z.f3907a.i().n();
            long j7 = Z.f3919n;
            Z.f3907a.i().n();
            boolean z5 = Z.f3920o;
            String D = Z.D();
            Z.f3907a.i().n();
            long j8 = Z.f3921p;
            boolean g6 = Z.g();
            Z.f3907a.i().n();
            boolean z6 = Z.f3923r;
            String v5 = Z.v();
            Z.f3907a.i().n();
            Boolean bool = Z.f3925t;
            Z.f3907a.i().n();
            long j9 = Z.f3926u;
            ArrayList h6 = Z.h();
            s8.b();
            if (this.f3994i.f3781g.x(str, m.f3739o0)) {
                str2 = Z.y();
            } else {
                str2 = null;
            }
            return new e7(str, s6, F, G, str3, j6, j7, (String) null, z5, false, D, j8, 0L, 0, g6, z6, false, v5, bool, j9, (List<String>) h6, str2);
        }
        this.f3994i.k().f3774n.a(str, "No app data available; dropping");
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c9, code lost:
        r10 = r9.f3994i.m().f4020h;
        r9.f3994i.f3788n.getClass();
        r10.b(java.lang.System.currentTimeMillis());
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e9, code lost:
        r12 = r14.get("Last-Modified");
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0138 A[Catch: all -> 0x00e4, TryCatch #1 {all -> 0x018f, blocks: (B:4:0x000c, B:5:0x000e, B:61:0x017a, B:6:0x0027, B:15:0x0043, B:60:0x0173, B:20:0x005f, B:24:0x007e, B:31:0x00c9, B:32:0x00df, B:36:0x00e9, B:39:0x00f5, B:41:0x00fb, B:46:0x0108, B:50:0x0121, B:52:0x0138, B:54:0x015c, B:56:0x0166, B:58:0x016c, B:59:0x0170, B:53:0x0146, B:47:0x0110, B:49:0x011a), top: B:69:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0146 A[Catch: all -> 0x00e4, TryCatch #1 {all -> 0x018f, blocks: (B:4:0x000c, B:5:0x000e, B:61:0x017a, B:6:0x0027, B:15:0x0043, B:60:0x0173, B:20:0x005f, B:24:0x007e, B:31:0x00c9, B:32:0x00df, B:36:0x00e9, B:39:0x00f5, B:41:0x00fb, B:46:0x0108, B:50:0x0121, B:52:0x0138, B:54:0x015c, B:56:0x0166, B:58:0x016c, B:59:0x0170, B:53:0x0146, B:47:0x0110, B:49:0x011a), top: B:69:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.lang.String r10, int r11, java.lang.Throwable r12, byte[] r13, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r14) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.v6.c(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    public final void g(u0.a aVar, long j6, boolean z5) {
        String str;
        a7 a7Var;
        boolean z6;
        String str2;
        if (z5) {
            str = "_se";
        } else {
            str = "_lte";
        }
        a7 d02 = D().d0(aVar.v(), str);
        if (d02 != null && d02.e != null) {
            String v5 = aVar.v();
            this.f3994i.f3788n.getClass();
            a7Var = new a7(v5, "auto", str, System.currentTimeMillis(), Long.valueOf(((Long) d02.e).longValue() + j6));
        } else {
            String v6 = aVar.v();
            this.f3994i.f3788n.getClass();
            a7Var = new a7(v6, "auto", str, System.currentTimeMillis(), Long.valueOf(j6));
        }
        y0.a L = n1.y0.L();
        L.n(str);
        this.f3994i.f3788n.getClass();
        L.o(System.currentTimeMillis());
        L.p(((Long) a7Var.e).longValue());
        n1.y0 y0Var = (n1.y0) L.m();
        int x5 = z6.x(aVar, str);
        if (x5 >= 0) {
            if (aVar.f2875c) {
                aVar.k();
                aVar.f2875c = false;
            }
            n1.u0.x((n1.u0) aVar.f2874b, x5, y0Var);
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z6) {
            if (aVar.f2875c) {
                aVar.k();
                aVar.f2875c = false;
            }
            n1.u0.B((n1.u0) aVar.f2874b, y0Var);
        }
        if (j6 > 0) {
            D().U(a7Var);
            if (z5) {
                str2 = "session-scoped";
            } else {
                str2 = "lifetime";
            }
            this.f3994i.k().f3775o.c("Updated engagement user property. scope, value", str2, a7Var.e);
        }
    }

    @Override // p1.y4
    public final u1.a h() {
        return this.f3994i.f3780f;
    }

    @Override // p1.y4
    public final j4 i() {
        return this.f3994i.i();
    }

    @Override // p1.y4
    public final e1.c j() {
        return this.f3994i.f3788n;
    }

    @Override // p1.y4
    public final m3 k() {
        return this.f3994i.k();
    }

    @Override // p1.y4
    public final Context l() {
        return this.f3994i.f3776a;
    }

    public final void m(k kVar, e7 e7Var) {
        boolean z5;
        List<n7> H;
        List<n7> H2;
        List<n7> H3;
        List<String> list;
        k kVar2 = kVar;
        a1.n.g(e7Var);
        a1.n.d(e7Var.f3518a);
        K();
        G();
        String str = e7Var.f3518a;
        long j6 = kVar2.f3673d;
        F();
        if (TextUtils.isEmpty(e7Var.f3519b) && TextUtils.isEmpty(e7Var.f3534r)) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5) {
            return;
        }
        if (!e7Var.f3524h) {
            A(e7Var);
            return;
        }
        if (this.f3994i.f3781g.x(str, m.f3716c0) && (list = e7Var.f3537u) != null) {
            if (list.contains(kVar2.f3670a)) {
                Bundle h6 = kVar2.f3671b.h();
                h6.putLong("ga_safelisted", 1L);
                kVar2 = new k(kVar2.f3670a, new j(h6), kVar2.f3672c, kVar2.f3673d);
            } else {
                this.f3994i.k().f3774n.d("Dropping non-safelisted event. appId, event name, origin", str, kVar2.f3670a, kVar2.f3672c);
                return;
            }
        }
        D().h0();
        try {
            d D = D();
            a1.n.d(str);
            D.n();
            D.s();
            int i6 = (j6 > 0L ? 1 : (j6 == 0L ? 0 : -1));
            if (i6 < 0) {
                D.k().f3770j.c("Invalid time querying timed out conditional properties", m3.x(str), Long.valueOf(j6));
                H = Collections.emptyList();
            } else {
                H = D.H("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str, String.valueOf(j6)});
            }
            for (n7 n7Var : H) {
                if (n7Var != null) {
                    this.f3994i.k().f3775o.d("User property timed out", n7Var.f3829a, this.f3994i.p().B(n7Var.f3831c.f4071b), n7Var.f3831c.h());
                    k kVar3 = n7Var.f3834g;
                    if (kVar3 != null) {
                        v(new k(kVar3, j6), e7Var);
                    }
                    D().f0(str, n7Var.f3831c.f4071b);
                }
            }
            d D2 = D();
            a1.n.d(str);
            D2.n();
            D2.s();
            if (i6 < 0) {
                D2.k().f3770j.c("Invalid time querying expired conditional properties", m3.x(str), Long.valueOf(j6));
                H2 = Collections.emptyList();
            } else {
                H2 = D2.H("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str, String.valueOf(j6)});
            }
            ArrayList arrayList = new ArrayList(H2.size());
            for (n7 n7Var2 : H2) {
                if (n7Var2 != null) {
                    this.f3994i.k().f3775o.d("User property expired", n7Var2.f3829a, this.f3994i.p().B(n7Var2.f3831c.f4071b), n7Var2.f3831c.h());
                    D().a0(str, n7Var2.f3831c.f4071b);
                    k kVar4 = n7Var2.f3838k;
                    if (kVar4 != null) {
                        arrayList.add(kVar4);
                    }
                    D().f0(str, n7Var2.f3831c.f4071b);
                }
            }
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                v(new k((k) obj, j6), e7Var);
            }
            d D3 = D();
            String str2 = kVar2.f3670a;
            a1.n.d(str);
            a1.n.d(str2);
            D3.n();
            D3.s();
            if (i6 < 0) {
                D3.k().f3770j.d("Invalid time querying triggered conditional properties", m3.x(str), D3.o().w(str2), Long.valueOf(j6));
                H3 = Collections.emptyList();
            } else {
                H3 = D3.H("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str, str2, String.valueOf(j6)});
            }
            ArrayList arrayList2 = new ArrayList(H3.size());
            for (n7 n7Var3 : H3) {
                if (n7Var3 != null) {
                    y6 y6Var = n7Var3.f3831c;
                    a7 a7Var = new a7(n7Var3.f3829a, n7Var3.f3830b, y6Var.f4071b, j6, y6Var.h());
                    if (D().U(a7Var)) {
                        this.f3994i.k().f3775o.d("User property triggered", n7Var3.f3829a, this.f3994i.p().B(a7Var.f3445c), a7Var.e);
                    } else {
                        this.f3994i.k().f3767g.d("Too many active user properties, ignoring", m3.x(n7Var3.f3829a), this.f3994i.p().B(a7Var.f3445c), a7Var.e);
                    }
                    k kVar5 = n7Var3.f3836i;
                    if (kVar5 != null) {
                        arrayList2.add(kVar5);
                    }
                    n7Var3.f3831c = new y6(a7Var);
                    n7Var3.e = true;
                    D().V(n7Var3);
                }
            }
            v(kVar2, e7Var);
            int size2 = arrayList2.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj2 = arrayList2.get(i8);
                i8++;
                v(new k((k) obj2, j6), e7Var);
            }
            D().x();
        } finally {
            D().k0();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0095, code lost:
        if (android.text.TextUtils.isEmpty(r2) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(p1.s3 r13) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.v6.n(p1.s3):void");
    }

    public final void o(y6 y6Var, e7 e7Var) {
        K();
        G();
        if (!E(e7Var)) {
            return;
        }
        if (!e7Var.f3524h) {
            A(e7Var);
            return;
        }
        int n02 = this.f3994i.o().n0(y6Var.f4071b);
        int i6 = 0;
        if (n02 != 0) {
            this.f3994i.o();
            String E = c7.E(24, y6Var.f4071b, true);
            String str = y6Var.f4071b;
            if (str != null) {
                i6 = str.length();
            }
            this.f3994i.o().G(n02, "_ev", E, i6);
            return;
        }
        int g02 = this.f3994i.o().g0(y6Var.h(), y6Var.f4071b);
        if (g02 != 0) {
            this.f3994i.o();
            String E2 = c7.E(24, y6Var.f4071b, true);
            Object h6 = y6Var.h();
            if (h6 != null && ((h6 instanceof String) || (h6 instanceof CharSequence))) {
                i6 = String.valueOf(h6).length();
            }
            this.f3994i.o().G(g02, "_ev", E2, i6);
            return;
        }
        Object o02 = this.f3994i.o().o0(y6Var.h(), y6Var.f4071b);
        if (o02 == null) {
            return;
        }
        if ("_sid".equals(y6Var.f4071b)) {
            long j6 = y6Var.f4072c;
            String str2 = y6Var.f4074f;
            long j7 = 0;
            a7 d02 = D().d0(e7Var.f3518a, "_sno");
            if (d02 != null) {
                Object obj = d02.e;
                if (obj instanceof Long) {
                    j7 = ((Long) obj).longValue();
                    o(new y6("_sno", str2, j6, Long.valueOf(j7 + 1)), e7Var);
                }
            }
            if (d02 != null) {
                this.f3994i.k().f3770j.a(d02.e, "Retrieved last session number from database does not contain a valid (long) value");
            }
            h K = D().K(e7Var.f3518a, "_s");
            if (K != null) {
                j7 = K.f3584c;
                this.f3994i.k().f3775o.a(Long.valueOf(j7), "Backfill the session number. Last used session number");
            }
            o(new y6("_sno", str2, j6, Long.valueOf(j7 + 1)), e7Var);
        }
        a7 a7Var = new a7(e7Var.f3518a, y6Var.f4074f, y6Var.f4071b, y6Var.f4072c, o02);
        this.f3994i.k().f3775o.c("Setting user property", this.f3994i.p().B(a7Var.f3445c), o02);
        D().h0();
        try {
            A(e7Var);
            boolean U = D().U(a7Var);
            D().x();
            if (!U) {
                this.f3994i.k().f3767g.c("Too many unique user properties are set. Ignoring user property", this.f3994i.p().B(a7Var.f3445c), a7Var.e);
                this.f3994i.o().G(9, null, null, 0);
            }
        } finally {
            D().k0();
        }
    }

    public final void p(n7 n7Var, e7 e7Var) {
        k kVar;
        boolean z5;
        a1.n.g(n7Var);
        a1.n.d(n7Var.f3829a);
        a1.n.g(n7Var.f3830b);
        a1.n.g(n7Var.f3831c);
        a1.n.d(n7Var.f3831c.f4071b);
        K();
        G();
        if (!E(e7Var)) {
            return;
        }
        if (!e7Var.f3524h) {
            A(e7Var);
            return;
        }
        n7 n7Var2 = new n7(n7Var);
        boolean z6 = false;
        n7Var2.e = false;
        D().h0();
        try {
            n7 e02 = D().e0(n7Var2.f3829a, n7Var2.f3831c.f4071b);
            if (e02 != null && !e02.f3830b.equals(n7Var2.f3830b)) {
                this.f3994i.k().f3770j.d("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.f3994i.p().B(n7Var2.f3831c.f4071b), n7Var2.f3830b, e02.f3830b);
            }
            if (e02 != null && (z5 = e02.e)) {
                n7Var2.f3830b = e02.f3830b;
                n7Var2.f3832d = e02.f3832d;
                n7Var2.f3835h = e02.f3835h;
                n7Var2.f3833f = e02.f3833f;
                n7Var2.f3836i = e02.f3836i;
                n7Var2.e = z5;
                y6 y6Var = n7Var2.f3831c;
                n7Var2.f3831c = new y6(y6Var.f4071b, e02.f3831c.f4074f, e02.f3831c.f4072c, y6Var.h());
            } else if (TextUtils.isEmpty(n7Var2.f3833f)) {
                y6 y6Var2 = n7Var2.f3831c;
                n7Var2.f3831c = new y6(y6Var2.f4071b, n7Var2.f3831c.f4074f, n7Var2.f3832d, y6Var2.h());
                n7Var2.e = true;
                z6 = true;
            }
            if (n7Var2.e) {
                y6 y6Var3 = n7Var2.f3831c;
                a7 a7Var = new a7(n7Var2.f3829a, n7Var2.f3830b, y6Var3.f4071b, y6Var3.f4072c, y6Var3.h());
                if (D().U(a7Var)) {
                    this.f3994i.k().f3774n.d("User property updated immediately", n7Var2.f3829a, this.f3994i.p().B(a7Var.f3445c), a7Var.e);
                } else {
                    this.f3994i.k().f3767g.d("(2)Too many active user properties, ignoring", m3.x(n7Var2.f3829a), this.f3994i.p().B(a7Var.f3445c), a7Var.e);
                }
                if (z6 && (kVar = n7Var2.f3836i) != null) {
                    v(new k(kVar, n7Var2.f3832d), e7Var);
                }
            }
            if (D().V(n7Var2)) {
                this.f3994i.k().f3774n.d("Conditional property added", n7Var2.f3829a, this.f3994i.p().B(n7Var2.f3831c.f4071b), n7Var2.f3831c.h());
            } else {
                this.f3994i.k().f3767g.d("Too many conditional properties, ignoring", m3.x(n7Var2.f3829a), this.f3994i.p().B(n7Var2.f3831c.f4071b), n7Var2.f3831c.h());
            }
            D().x();
        } finally {
            D().k0();
        }
    }

    public final boolean q(q0.a aVar, q0.a aVar2) {
        String G;
        a1.n.b("_e".equals(aVar.r()));
        F();
        n1.s0 G2 = z6.G((n1.q0) aVar.m(), "_sc");
        String str = null;
        if (G2 == null) {
            G = null;
        } else {
            G = G2.G();
        }
        F();
        n1.s0 G3 = z6.G((n1.q0) aVar2.m(), "_pc");
        if (G3 != null) {
            str = G3.G();
        }
        if (str != null && str.equals(G)) {
            u(aVar, aVar2);
            return true;
        }
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:649:0x0fe2
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    public final boolean r(long r75) {
        /*
            Method dump skipped, instructions count: 7626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.v6.r(long):boolean");
    }

    public final void s() {
        K();
        if (!this.f4001p && !this.f4002q && !this.f4003r) {
            this.f3994i.k().f3775o.b("Stopping uploading service(s)");
            ArrayList arrayList = this.f3998m;
            if (arrayList == null) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            this.f3998m.clear();
            return;
        }
        this.f3994i.k().f3775o.d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.f4001p), Boolean.valueOf(this.f4002q), Boolean.valueOf(this.f4003r));
    }

    public final Boolean t(s3 s3Var) {
        try {
            if (s3Var.G() != -2147483648L) {
                if (s3Var.G() == g1.c.a(this.f3994i.f3776a).b(s3Var.l(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = g1.c.a(this.f3994i.f3776a).b(s3Var.l(), 0).versionName;
                if (s3Var.F() != null && s3Var.F().equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final void u(q0.a aVar, q0.a aVar2) {
        a1.n.b("_e".equals(aVar.r()));
        F();
        n1.s0 G = z6.G((n1.q0) aVar.m(), "_et");
        if (G.I() && G.J() > 0) {
            long J = G.J();
            F();
            n1.s0 G2 = z6.G((n1.q0) aVar2.m(), "_et");
            if (G2 != null && G2.J() > 0) {
                J += G2.J();
            }
            F().O(aVar2, "_et", Long.valueOf(J));
            F().O(aVar, "_fr", 1L);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:100|(1:102)(1:560)|103|(2:105|(1:107)(6:108|109|(3:111|112|(0))|550|112|(0)))|551|552|553|554|109|(0)|550|112|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x03a0, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x03a2, code lost:
        r7.k().A().c("Error pruning currencies. appId", p1.m3.x(r15), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x0c30, code lost:
        r6 = B().D(r12.f3619a, r12.f3620b);
        r9 = D().J(L(), r12.f3619a, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x0c50, code lost:
        if (r6 == false) goto L451;
     */
    /* JADX WARN: Code restructure failed: missing block: B:494:0x0c52, code lost:
        r9 = r9.e;
        r6 = r48.f3994i.e();
        r11 = r12.f3619a;
        r6.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x0c68, code lost:
        if (r9 >= r6.u(r11, p1.m.f3738o)) goto L451;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x0c6a, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x0c6c, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0249, code lost:
        if ("refund".equals(r2.f3670a) == false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03db A[Catch: all -> 0x024c, TryCatch #27 {all -> 0x024c, blocks: (B:61:0x0239, B:63:0x0243, B:77:0x0266, B:81:0x0274, B:83:0x028b, B:85:0x0297, B:92:0x02ad, B:94:0x02c2, B:101:0x02ff, B:103:0x0305, B:105:0x0313, B:107:0x031b, B:109:0x0325, B:111:0x032f, B:114:0x0336, B:122:0x03d1, B:124:0x03db, B:129:0x0417, B:139:0x0457, B:145:0x04a2, B:147:0x04a7, B:148:0x04c0, B:152:0x04d1, B:154:0x04e5, B:156:0x04ea, B:157:0x0503, B:162:0x0525, B:166:0x054a, B:167:0x0563, B:177:0x05b1, B:180:0x05d7, B:182:0x05e5, B:184:0x05eb, B:188:0x0602, B:191:0x063d, B:200:0x0676, B:204:0x06b5, B:209:0x06d3, B:115:0x0365, B:116:0x0387, B:121:0x03b3, B:120:0x03a2, B:108:0x0320, B:97:0x02cc, B:98:0x02ef, B:100:0x02fb), top: B:592:0x0239, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0417 A[Catch: all -> 0x024c, TRY_LEAVE, TryCatch #27 {all -> 0x024c, blocks: (B:61:0x0239, B:63:0x0243, B:77:0x0266, B:81:0x0274, B:83:0x028b, B:85:0x0297, B:92:0x02ad, B:94:0x02c2, B:101:0x02ff, B:103:0x0305, B:105:0x0313, B:107:0x031b, B:109:0x0325, B:111:0x032f, B:114:0x0336, B:122:0x03d1, B:124:0x03db, B:129:0x0417, B:139:0x0457, B:145:0x04a2, B:147:0x04a7, B:148:0x04c0, B:152:0x04d1, B:154:0x04e5, B:156:0x04ea, B:157:0x0503, B:162:0x0525, B:166:0x054a, B:167:0x0563, B:177:0x05b1, B:180:0x05d7, B:182:0x05e5, B:184:0x05eb, B:188:0x0602, B:191:0x063d, B:200:0x0676, B:204:0x06b5, B:209:0x06d3, B:115:0x0365, B:116:0x0387, B:121:0x03b3, B:120:0x03a2, B:108:0x0320, B:97:0x02cc, B:98:0x02ef, B:100:0x02fb), top: B:592:0x0239, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0457 A[Catch: all -> 0x024c, TRY_ENTER, TRY_LEAVE, TryCatch #27 {all -> 0x024c, blocks: (B:61:0x0239, B:63:0x0243, B:77:0x0266, B:81:0x0274, B:83:0x028b, B:85:0x0297, B:92:0x02ad, B:94:0x02c2, B:101:0x02ff, B:103:0x0305, B:105:0x0313, B:107:0x031b, B:109:0x0325, B:111:0x032f, B:114:0x0336, B:122:0x03d1, B:124:0x03db, B:129:0x0417, B:139:0x0457, B:145:0x04a2, B:147:0x04a7, B:148:0x04c0, B:152:0x04d1, B:154:0x04e5, B:156:0x04ea, B:157:0x0503, B:162:0x0525, B:166:0x054a, B:167:0x0563, B:177:0x05b1, B:180:0x05d7, B:182:0x05e5, B:184:0x05eb, B:188:0x0602, B:191:0x063d, B:200:0x0676, B:204:0x06b5, B:209:0x06d3, B:115:0x0365, B:116:0x0387, B:121:0x03b3, B:120:0x03a2, B:108:0x0320, B:97:0x02cc, B:98:0x02ef, B:100:0x02fb), top: B:592:0x0239, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04a2 A[Catch: all -> 0x024c, TRY_ENTER, TryCatch #27 {all -> 0x024c, blocks: (B:61:0x0239, B:63:0x0243, B:77:0x0266, B:81:0x0274, B:83:0x028b, B:85:0x0297, B:92:0x02ad, B:94:0x02c2, B:101:0x02ff, B:103:0x0305, B:105:0x0313, B:107:0x031b, B:109:0x0325, B:111:0x032f, B:114:0x0336, B:122:0x03d1, B:124:0x03db, B:129:0x0417, B:139:0x0457, B:145:0x04a2, B:147:0x04a7, B:148:0x04c0, B:152:0x04d1, B:154:0x04e5, B:156:0x04ea, B:157:0x0503, B:162:0x0525, B:166:0x054a, B:167:0x0563, B:177:0x05b1, B:180:0x05d7, B:182:0x05e5, B:184:0x05eb, B:188:0x0602, B:191:0x063d, B:200:0x0676, B:204:0x06b5, B:209:0x06d3, B:115:0x0365, B:116:0x0387, B:121:0x03b3, B:120:0x03a2, B:108:0x0320, B:97:0x02cc, B:98:0x02ef, B:100:0x02fb), top: B:592:0x0239, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0266 A[Catch: all -> 0x024c, TRY_ENTER, TRY_LEAVE, TryCatch #27 {all -> 0x024c, blocks: (B:61:0x0239, B:63:0x0243, B:77:0x0266, B:81:0x0274, B:83:0x028b, B:85:0x0297, B:92:0x02ad, B:94:0x02c2, B:101:0x02ff, B:103:0x0305, B:105:0x0313, B:107:0x031b, B:109:0x0325, B:111:0x032f, B:114:0x0336, B:122:0x03d1, B:124:0x03db, B:129:0x0417, B:139:0x0457, B:145:0x04a2, B:147:0x04a7, B:148:0x04c0, B:152:0x04d1, B:154:0x04e5, B:156:0x04ea, B:157:0x0503, B:162:0x0525, B:166:0x054a, B:167:0x0563, B:177:0x05b1, B:180:0x05d7, B:182:0x05e5, B:184:0x05eb, B:188:0x0602, B:191:0x063d, B:200:0x0676, B:204:0x06b5, B:209:0x06d3, B:115:0x0365, B:116:0x0387, B:121:0x03b3, B:120:0x03a2, B:108:0x0320, B:97:0x02cc, B:98:0x02ef, B:100:0x02fb), top: B:592:0x0239, inners: #8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(p1.k r49, p1.e7 r50) {
        /*
            Method dump skipped, instructions count: 3321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.v6.v(p1.k, p1.e7):void");
    }

    public final void x(y6 y6Var, e7 e7Var) {
        long j6;
        K();
        G();
        if (!E(e7Var)) {
            return;
        }
        if (!e7Var.f3524h) {
            A(e7Var);
        } else if ("_npa".equals(y6Var.f4071b) && e7Var.f3535s != null) {
            this.f3994i.k().f3774n.b("Falling back to manifest metadata value for ad personalization");
            this.f3994i.f3788n.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (e7Var.f3535s.booleanValue()) {
                j6 = 1;
            } else {
                j6 = 0;
            }
            o(new y6("_npa", "auto", currentTimeMillis, Long.valueOf(j6)), e7Var);
        } else {
            this.f3994i.k().f3774n.a(this.f3994i.p().B(y6Var.f4071b), "Removing user property");
            D().h0();
            try {
                A(e7Var);
                D().a0(e7Var.f3518a, y6Var.f4071b);
                D().x();
                this.f3994i.k().f3774n.a(this.f3994i.p().B(y6Var.f4071b), "User property removed");
            } finally {
                D().k0();
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:92|93|(2:95|(8:97|(3:99|(2:101|(1:103))(1:122)|104)(1:123)|105|(1:107)(1:121)|108|109|110|(4:112|(1:114)|115|(1:117))))|124|109|110|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x038e, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x038f, code lost:
        r22.f3994i.k().f3767g.c("Application info is null, first open report might be inaccurate. appId", p1.m3.x(r23.f3518a), r0);
        r15 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03a5 A[Catch: all -> 0x04a4, TryCatch #1 {all -> 0x04a4, blocks: (B:24:0x00a8, B:26:0x00b6, B:42:0x010c, B:44:0x0118, B:46:0x012f, B:47:0x0155, B:49:0x01a0, B:52:0x01b1, B:55:0x01c3, B:57:0x01ce, B:61:0x01db, B:63:0x01e6, B:65:0x01ec, B:69:0x01fb, B:71:0x01fe, B:73:0x0223, B:75:0x0228, B:81:0x0248, B:84:0x025d, B:86:0x0283, B:87:0x028f, B:89:0x02be, B:91:0x02ca, B:93:0x02ce, B:94:0x02d1, B:96:0x02ee, B:135:0x03c1, B:136:0x03c4, B:147:0x0436, B:149:0x0444, B:151:0x045c, B:152:0x0463, B:156:0x0495, B:98:0x0306, B:103:0x032d, B:105:0x0335, B:107:0x033d, B:111:0x0350, B:115:0x035f, B:119:0x036a, B:122:0x037e, B:125:0x038f, B:127:0x03a5, B:129:0x03ab, B:130:0x03b0, B:132:0x03b6, B:112:0x0356, B:101:0x0317, B:139:0x03e0, B:141:0x0413, B:143:0x041b, B:145:0x041f, B:146:0x0422, B:153:0x0478, B:155:0x047c, B:78:0x0238, B:28:0x00c0, B:30:0x00c4, B:34:0x00d3, B:36:0x00eb, B:38:0x00f5, B:41:0x00fc), top: B:164:0x00a8, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0478 A[Catch: all -> 0x04a4, TryCatch #1 {all -> 0x04a4, blocks: (B:24:0x00a8, B:26:0x00b6, B:42:0x010c, B:44:0x0118, B:46:0x012f, B:47:0x0155, B:49:0x01a0, B:52:0x01b1, B:55:0x01c3, B:57:0x01ce, B:61:0x01db, B:63:0x01e6, B:65:0x01ec, B:69:0x01fb, B:71:0x01fe, B:73:0x0223, B:75:0x0228, B:81:0x0248, B:84:0x025d, B:86:0x0283, B:87:0x028f, B:89:0x02be, B:91:0x02ca, B:93:0x02ce, B:94:0x02d1, B:96:0x02ee, B:135:0x03c1, B:136:0x03c4, B:147:0x0436, B:149:0x0444, B:151:0x045c, B:152:0x0463, B:156:0x0495, B:98:0x0306, B:103:0x032d, B:105:0x0335, B:107:0x033d, B:111:0x0350, B:115:0x035f, B:119:0x036a, B:122:0x037e, B:125:0x038f, B:127:0x03a5, B:129:0x03ab, B:130:0x03b0, B:132:0x03b6, B:112:0x0356, B:101:0x0317, B:139:0x03e0, B:141:0x0413, B:143:0x041b, B:145:0x041f, B:146:0x0422, B:153:0x0478, B:155:0x047c, B:78:0x0238, B:28:0x00c0, B:30:0x00c4, B:34:0x00d3, B:36:0x00eb, B:38:0x00f5, B:41:0x00fc), top: B:164:0x00a8, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0228 A[Catch: all -> 0x04a4, TryCatch #1 {all -> 0x04a4, blocks: (B:24:0x00a8, B:26:0x00b6, B:42:0x010c, B:44:0x0118, B:46:0x012f, B:47:0x0155, B:49:0x01a0, B:52:0x01b1, B:55:0x01c3, B:57:0x01ce, B:61:0x01db, B:63:0x01e6, B:65:0x01ec, B:69:0x01fb, B:71:0x01fe, B:73:0x0223, B:75:0x0228, B:81:0x0248, B:84:0x025d, B:86:0x0283, B:87:0x028f, B:89:0x02be, B:91:0x02ca, B:93:0x02ce, B:94:0x02d1, B:96:0x02ee, B:135:0x03c1, B:136:0x03c4, B:147:0x0436, B:149:0x0444, B:151:0x045c, B:152:0x0463, B:156:0x0495, B:98:0x0306, B:103:0x032d, B:105:0x0335, B:107:0x033d, B:111:0x0350, B:115:0x035f, B:119:0x036a, B:122:0x037e, B:125:0x038f, B:127:0x03a5, B:129:0x03ab, B:130:0x03b0, B:132:0x03b6, B:112:0x0356, B:101:0x0317, B:139:0x03e0, B:141:0x0413, B:143:0x041b, B:145:0x041f, B:146:0x0422, B:153:0x0478, B:155:0x047c, B:78:0x0238, B:28:0x00c0, B:30:0x00c4, B:34:0x00d3, B:36:0x00eb, B:38:0x00f5, B:41:0x00fc), top: B:164:0x00a8, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0248 A[Catch: all -> 0x04a4, TRY_LEAVE, TryCatch #1 {all -> 0x04a4, blocks: (B:24:0x00a8, B:26:0x00b6, B:42:0x010c, B:44:0x0118, B:46:0x012f, B:47:0x0155, B:49:0x01a0, B:52:0x01b1, B:55:0x01c3, B:57:0x01ce, B:61:0x01db, B:63:0x01e6, B:65:0x01ec, B:69:0x01fb, B:71:0x01fe, B:73:0x0223, B:75:0x0228, B:81:0x0248, B:84:0x025d, B:86:0x0283, B:87:0x028f, B:89:0x02be, B:91:0x02ca, B:93:0x02ce, B:94:0x02d1, B:96:0x02ee, B:135:0x03c1, B:136:0x03c4, B:147:0x0436, B:149:0x0444, B:151:0x045c, B:152:0x0463, B:156:0x0495, B:98:0x0306, B:103:0x032d, B:105:0x0335, B:107:0x033d, B:111:0x0350, B:115:0x035f, B:119:0x036a, B:122:0x037e, B:125:0x038f, B:127:0x03a5, B:129:0x03ab, B:130:0x03b0, B:132:0x03b6, B:112:0x0356, B:101:0x0317, B:139:0x03e0, B:141:0x0413, B:143:0x041b, B:145:0x041f, B:146:0x0422, B:153:0x0478, B:155:0x047c, B:78:0x0238, B:28:0x00c0, B:30:0x00c4, B:34:0x00d3, B:36:0x00eb, B:38:0x00f5, B:41:0x00fc), top: B:164:0x00a8, inners: #0, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y(p1.e7 r23) {
        /*
            Method dump skipped, instructions count: 1197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.v6.y(p1.e7):void");
    }

    public final void z(n7 n7Var, e7 e7Var) {
        a1.n.g(n7Var);
        a1.n.d(n7Var.f3829a);
        a1.n.g(n7Var.f3831c);
        a1.n.d(n7Var.f3831c.f4071b);
        K();
        G();
        if (!E(e7Var)) {
            return;
        }
        if (!e7Var.f3524h) {
            A(e7Var);
            return;
        }
        D().h0();
        try {
            A(e7Var);
            n7 e02 = D().e0(n7Var.f3829a, n7Var.f3831c.f4071b);
            if (e02 != null) {
                this.f3994i.k().f3774n.c("Removing conditional user property", n7Var.f3829a, this.f3994i.p().B(n7Var.f3831c.f4071b));
                D().f0(n7Var.f3829a, n7Var.f3831c.f4071b);
                if (e02.e) {
                    D().a0(n7Var.f3829a, n7Var.f3831c.f4071b);
                }
                k kVar = n7Var.f3838k;
                if (kVar != null) {
                    Bundle bundle = null;
                    j jVar = kVar.f3671b;
                    if (jVar != null) {
                        bundle = jVar.h();
                    }
                    Bundle bundle2 = bundle;
                    c7 o6 = this.f3994i.o();
                    String str = n7Var.f3829a;
                    k kVar2 = n7Var.f3838k;
                    v(o6.F(str, kVar2.f3670a, bundle2, e02.f3830b, kVar2.f3673d), e7Var);
                }
            } else {
                this.f3994i.k().f3770j.c("Conditional user property doesn't exist", m3.x(n7Var.f3829a), this.f3994i.p().B(n7Var.f3831c.f4071b));
            }
            D().x();
        } finally {
            D().k0();
        }
    }
}
