package g5;

import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
/* compiled from: CacheControl.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1568a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f1569b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1570c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1571d;
    public final boolean e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f1572f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f1573g;

    /* renamed from: h  reason: collision with root package name */
    public final int f1574h;

    /* renamed from: i  reason: collision with root package name */
    public final int f1575i;

    /* renamed from: j  reason: collision with root package name */
    public final boolean f1576j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f1577k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f1578l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    public String f1579m;

    /* compiled from: CacheControl.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f1580a;

        /* renamed from: b  reason: collision with root package name */
        public int f1581b = -1;

        /* renamed from: c  reason: collision with root package name */
        public boolean f1582c;
    }

    static {
        a aVar = new a();
        aVar.f1580a = true;
        new c(aVar);
        a aVar2 = new a();
        aVar2.f1582c = true;
        int i6 = Integer.MAX_VALUE;
        long seconds = TimeUnit.SECONDS.toSeconds(Integer.MAX_VALUE);
        if (seconds <= 2147483647L) {
            i6 = (int) seconds;
        }
        aVar2.f1581b = i6;
        new c(aVar2);
    }

    public c(boolean z5, boolean z6, int i6, int i7, boolean z7, boolean z8, boolean z9, int i8, int i9, boolean z10, boolean z11, boolean z12, @Nullable String str) {
        this.f1568a = z5;
        this.f1569b = z6;
        this.f1570c = i6;
        this.f1571d = i7;
        this.e = z7;
        this.f1572f = z8;
        this.f1573g = z9;
        this.f1574h = i8;
        this.f1575i = i9;
        this.f1576j = z10;
        this.f1577k = z11;
        this.f1578l = z12;
        this.f1579m = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static g5.c a(g5.p r22) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g5.c.a(g5.p):g5.c");
    }

    public final String toString() {
        String str = this.f1579m;
        if (str == null) {
            StringBuilder sb = new StringBuilder();
            if (this.f1568a) {
                sb.append("no-cache, ");
            }
            if (this.f1569b) {
                sb.append("no-store, ");
            }
            if (this.f1570c != -1) {
                sb.append("max-age=");
                sb.append(this.f1570c);
                sb.append(", ");
            }
            if (this.f1571d != -1) {
                sb.append("s-maxage=");
                sb.append(this.f1571d);
                sb.append(", ");
            }
            if (this.e) {
                sb.append("private, ");
            }
            if (this.f1572f) {
                sb.append("public, ");
            }
            if (this.f1573g) {
                sb.append("must-revalidate, ");
            }
            if (this.f1574h != -1) {
                sb.append("max-stale=");
                sb.append(this.f1574h);
                sb.append(", ");
            }
            if (this.f1575i != -1) {
                sb.append("min-fresh=");
                sb.append(this.f1575i);
                sb.append(", ");
            }
            if (this.f1576j) {
                sb.append("only-if-cached, ");
            }
            if (this.f1577k) {
                sb.append("no-transform, ");
            }
            if (this.f1578l) {
                sb.append("immutable, ");
            }
            if (sb.length() == 0) {
                str = "";
            } else {
                sb.delete(sb.length() - 2, sb.length());
                str = sb.toString();
            }
            this.f1579m = str;
        }
        return str;
    }

    public c(a aVar) {
        this.f1568a = aVar.f1580a;
        this.f1569b = false;
        this.f1570c = -1;
        this.f1571d = -1;
        this.e = false;
        this.f1572f = false;
        this.f1573g = false;
        this.f1574h = aVar.f1581b;
        this.f1575i = -1;
        this.f1576j = aVar.f1582c;
        this.f1577k = false;
        this.f1578l = false;
    }
}
