package o;

import com.snaptube.exoplayer.impl.VideoPlayInfo;
/* loaded from: classes3.dex */
public final class bq8 {
    public static final a g = new a(null);
    public final int a;
    public long b;
    public long c;
    public int d;
    public boolean e;
    public boolean f;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final int a(com.snaptube.playerv2.views.b bVar, VideoPlayInfo videoPlayInfo) {
            int i;
            cr3.f(bVar, "component");
            cr3.f(videoPlayInfo, "info");
            int hashCode = bVar.hashCode() * 31;
            String str = videoPlayInfo.videoUrl;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            return hashCode + i;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public bq8(int i, long j, long j2, int i2, boolean z, boolean z2) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = i2;
        this.e = z;
        this.f = z2;
    }

    public final boolean a() {
        return this.e;
    }

    public final boolean b() {
        return this.f;
    }

    public final int c() {
        return this.d;
    }

    public final long d() {
        return this.c;
    }

    public final int e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bq8)) {
            return false;
        }
        bq8 bq8Var = (bq8) obj;
        if (this.a == bq8Var.a && this.b == bq8Var.b && this.c == bq8Var.c && this.d == bq8Var.d && this.e == bq8Var.e && this.f == bq8Var.f) {
            return true;
        }
        return false;
    }

    public final long f() {
        return this.b;
    }

    public final void g(boolean z) {
        this.e = z;
    }

    public final void h(boolean z) {
        this.f = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int a2 = ((((((this.a * 31) + gq5.a(this.b)) * 31) + gq5.a(this.c)) * 31) + this.d) * 31;
        boolean z = this.e;
        int i = 1;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (a2 + i2) * 31;
        boolean z2 = this.f;
        if (!z2) {
            i = z2 ? 1 : 0;
        }
        return i3 + i;
    }

    public final void i(int i) {
        this.d = i;
    }

    public final void j(long j) {
        this.c = j;
    }

    public final void k(long j) {
        this.b = j;
    }

    public String toString() {
        int i = this.a;
        long j = this.b;
        long j2 = this.c;
        int i2 = this.d;
        boolean z = this.e;
        boolean z2 = this.f;
        return "VideoPlayedSession(sessionId=" + i + ", startPlayTime=" + j + ", playedTime=" + j2 + ", playedCount=" + i2 + ", hasLogStart=" + z + ", hasLogStop=" + z2 + ")";
    }

    public /* synthetic */ bq8(int i, long j, long j2, int i2, boolean z, boolean z2, int i3, nf1 nf1Var) {
        this(i, (i3 & 2) != 0 ? 0L : j, (i3 & 4) == 0 ? j2 : 0L, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? false : z, (i3 & 32) == 0 ? z2 : false);
    }
}
