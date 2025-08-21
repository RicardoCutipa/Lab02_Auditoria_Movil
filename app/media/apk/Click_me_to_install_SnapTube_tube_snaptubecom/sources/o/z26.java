package o;

import kotlin.jvm.JvmOverloads;
/* loaded from: classes3.dex */
public final class z26 {
    public static final a i = new a(null);
    public static final z26 j = new z26(false, false, null, null, 0, 0, 0, 0, 255, null);
    public boolean a;
    public boolean b;
    public String c;
    public String d;
    public long e;
    public long f;
    public long g;
    public long h;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @JvmOverloads
    public z26() {
        this(false, false, null, null, 0L, 0L, 0L, 0L, 255, null);
    }

    public final long a() {
        return this.e;
    }

    public final long b() {
        return this.h;
    }

    public final String c() {
        return this.c;
    }

    public final long d() {
        return this.f;
    }

    public final long e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z26)) {
            return false;
        }
        z26 z26Var = (z26) obj;
        if (this.a == z26Var.a && this.b == z26Var.b && cr3.a(this.c, z26Var.c) && cr3.a(this.d, z26Var.d) && this.e == z26Var.e && this.f == z26Var.f && this.g == z26Var.g && this.h == z26Var.h) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        return this.b;
    }

    public final boolean g() {
        return this.a;
    }

    public final void h(long j2) {
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    public int hashCode() {
        int hashCode;
        boolean z = this.a;
        int i2 = 1;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i3 = r0 * 31;
        boolean z2 = this.b;
        if (!z2) {
            i2 = z2 ? 1 : 0;
        }
        int i4 = (i3 + i2) * 31;
        String str = this.c;
        int i5 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i6 = (i4 + hashCode) * 31;
        String str2 = this.d;
        if (str2 != null) {
            i5 = str2.hashCode();
        }
        return ((((((((i6 + i5) * 31) + gq5.a(this.e)) * 31) + gq5.a(this.f)) * 31) + gq5.a(this.g)) * 31) + gq5.a(this.h);
    }

    public final void i(String str) {
        this.d = str;
    }

    public final void j(long j2) {
        this.h = j2;
    }

    public final void k(String str) {
        this.c = str;
    }

    public final void l(long j2) {
        this.f = j2;
    }

    public final void m(boolean z) {
        this.b = z;
    }

    public final void n(boolean z) {
        this.a = z;
    }

    public final void o(long j2) {
        this.g = j2;
    }

    public String toString() {
        boolean z = this.a;
        boolean z2 = this.b;
        String str = this.c;
        String str2 = this.d;
        long j2 = this.e;
        long j3 = this.f;
        long j4 = this.g;
        long j5 = this.h;
        return "PreloadState(isUrlParsed=" + z + ", isTargetBufferCached=" + z2 + ", quality=" + str + ", downloadUrl=" + str2 + ", cachedBufferBytes=" + j2 + ", targetBufferBytes=" + j3 + ", videoSize=" + j4 + ", durationInSecond=" + j5 + ")";
    }

    public z26(boolean z, boolean z2, String str, String str2, long j2, long j3, long j4, long j5) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = str2;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = j5;
    }

    public /* synthetic */ z26(boolean z, boolean z2, String str, String str2, long j2, long j3, long j4, long j5, int i2, nf1 nf1Var) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) == 0 ? z2 : false, (i2 & 4) != 0 ? null : str, (i2 & 8) == 0 ? str2 : null, (i2 & 16) != 0 ? 0L : j2, (i2 & 32) != 0 ? 0L : j3, (i2 & 64) != 0 ? 0L : j4, (i2 & 128) == 0 ? j5 : 0L);
    }
}
