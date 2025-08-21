package o;

import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes5.dex */
public class an6 {
    public static final an6 f = new an6();
    public static final wm6 g = new b();
    public final AtomicReference a = new AtomicReference();
    public final AtomicReference b = new AtomicReference();
    public final AtomicReference c = new AtomicReference();
    public final AtomicReference d = new AtomicReference();
    public final AtomicReference e = new AtomicReference();

    /* loaded from: classes5.dex */
    public class a extends vm6 {
        public a() {
        }
    }

    /* loaded from: classes5.dex */
    public static class b extends wm6 {
    }

    public static an6 c() {
        return f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
        r2 = "rxjava.plugin." + r7.substring(0, r7.length() - 6).substring(14) + ".impl";
        r1 = r10.getProperty(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0087, code lost:
        if (r1 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a8, code lost:
        throw new java.lang.IllegalStateException("Implementing class declaration for " + r0 + " missing: " + r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object e(java.lang.Class r9, java.util.Properties r10) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.an6.e(java.lang.Class, java.util.Properties):java.lang.Object");
    }

    public static Properties h() {
        try {
            return System.getProperties();
        } catch (SecurityException unused) {
            return new Properties();
        }
    }

    public vm6 a() {
        if (this.d.get() == null) {
            Object e = e(vm6.class, h());
            if (e == null) {
                f24.a(this.d, null, new a());
            } else {
                f24.a(this.d, null, (vm6) e);
            }
        }
        return (vm6) this.d.get();
    }

    public wm6 b() {
        if (this.a.get() == null) {
            Object e = e(wm6.class, h());
            if (e == null) {
                f24.a(this.a, null, g);
            } else {
                f24.a(this.a, null, (wm6) e);
            }
        }
        return (wm6) this.a.get();
    }

    public ym6 d() {
        if (this.b.get() == null) {
            Object e = e(ym6.class, h());
            if (e == null) {
                f24.a(this.b, null, zm6.f());
            } else {
                f24.a(this.b, null, (ym6) e);
            }
        }
        return (ym6) this.b.get();
    }

    public cn6 f() {
        if (this.e.get() == null) {
            Object e = e(cn6.class, h());
            if (e == null) {
                f24.a(this.e, null, cn6.h());
            } else {
                f24.a(this.e, null, (cn6) e);
            }
        }
        return (cn6) this.e.get();
    }

    public dn6 g() {
        if (this.c.get() == null) {
            Object e = e(dn6.class, h());
            if (e == null) {
                f24.a(this.c, null, en6.f());
            } else {
                f24.a(this.c, null, (dn6) e);
            }
        }
        return (dn6) this.c.get();
    }
}
