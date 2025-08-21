package o;

import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
/* loaded from: classes3.dex */
public final class tr5 {
    public final int a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final long e;
    public final int f;
    public final String g;
    public final String h;
    public final String i;
    public final VideoInfo.ExtractFrom j;
    public final VideoDetailInfo k;
    public final int l;
    public final String m;
    public final String n;

    /* renamed from: o  reason: collision with root package name */
    public final long f659o;
    public final boolean p;
    public final String q;
    public final long r;
    public final int s;
    public final boolean t;
    public final long u;
    public final long v;
    public final String w;
    public final long x;
    public final long y;
    public final int z;

    public tr5(int i, long j, boolean z, boolean z2, long j2, int i2, String str, String str2, String str3, VideoInfo.ExtractFrom extractFrom, VideoDetailInfo videoDetailInfo, int i3, String str4, String str5, long j3, boolean z3, String str6, long j4, int i4, boolean z4, long j5, long j6, String str7, long j7, long j8, int i5) {
        this.a = i;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.e = j2;
        this.f = i2;
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = extractFrom;
        this.k = videoDetailInfo;
        this.l = i3;
        this.m = str4;
        this.n = str5;
        this.f659o = j3;
        this.p = z3;
        this.q = str6;
        this.r = j4;
        this.s = i4;
        this.t = z4;
        this.u = j5;
        this.v = j6;
        this.w = str7;
        this.x = j7;
        this.y = j8;
        this.z = i5;
    }

    public final long a() {
        return this.f659o;
    }

    public final long b() {
        return this.e;
    }

    public final long c() {
        return this.r;
    }

    public final String d() {
        return this.w;
    }

    public final VideoInfo.ExtractFrom e() {
        return this.j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tr5)) {
            return false;
        }
        tr5 tr5Var = (tr5) obj;
        if (this.a == tr5Var.a && this.b == tr5Var.b && this.c == tr5Var.c && this.d == tr5Var.d && this.e == tr5Var.e && this.f == tr5Var.f && cr3.a(this.g, tr5Var.g) && cr3.a(this.h, tr5Var.h) && cr3.a(this.i, tr5Var.i) && this.j == tr5Var.j && cr3.a(this.k, tr5Var.k) && this.l == tr5Var.l && cr3.a(this.m, tr5Var.m) && cr3.a(this.n, tr5Var.n) && this.f659o == tr5Var.f659o && this.p == tr5Var.p && cr3.a(this.q, tr5Var.q) && this.r == tr5Var.r && this.s == tr5Var.s && this.t == tr5Var.t && this.u == tr5Var.u && this.v == tr5Var.v && cr3.a(this.w, tr5Var.w) && this.x == tr5Var.x && this.y == tr5Var.y && this.z == tr5Var.z) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        return this.d;
    }

    public final boolean g() {
        return this.t;
    }

    public final long h() {
        return this.x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int a = ((this.a * 31) + gq5.a(this.b)) * 31;
        boolean z = this.c;
        int i = 1;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (a + i2) * 31;
        boolean z2 = this.d;
        int i4 = z2;
        if (z2 != 0) {
            i4 = 1;
        }
        int a2 = (((((i3 + i4) * 31) + gq5.a(this.e)) * 31) + this.f) * 31;
        String str = this.g;
        int i5 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i6 = (a2 + hashCode) * 31;
        String str2 = this.h;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i7 = (i6 + hashCode2) * 31;
        String str3 = this.i;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i8 = (i7 + hashCode3) * 31;
        VideoInfo.ExtractFrom extractFrom = this.j;
        if (extractFrom == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = extractFrom.hashCode();
        }
        int i9 = (i8 + hashCode4) * 31;
        VideoDetailInfo videoDetailInfo = this.k;
        if (videoDetailInfo == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = videoDetailInfo.hashCode();
        }
        int i10 = (((i9 + hashCode5) * 31) + this.l) * 31;
        String str4 = this.m;
        if (str4 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str4.hashCode();
        }
        int i11 = (i10 + hashCode6) * 31;
        String str5 = this.n;
        if (str5 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str5.hashCode();
        }
        int a3 = (((i11 + hashCode7) * 31) + gq5.a(this.f659o)) * 31;
        boolean z3 = this.p;
        int i12 = z3;
        if (z3 != 0) {
            i12 = 1;
        }
        int i13 = (a3 + i12) * 31;
        String str6 = this.q;
        if (str6 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str6.hashCode();
        }
        int a4 = (((((i13 + hashCode8) * 31) + gq5.a(this.r)) * 31) + this.s) * 31;
        boolean z4 = this.t;
        if (!z4) {
            i = z4 ? 1 : 0;
        }
        int a5 = (((((a4 + i) * 31) + gq5.a(this.u)) * 31) + gq5.a(this.v)) * 31;
        String str7 = this.w;
        if (str7 != null) {
            i5 = str7.hashCode();
        }
        return ((((((a5 + i5) * 31) + gq5.a(this.x)) * 31) + gq5.a(this.y)) * 31) + this.z;
    }

    public final boolean i() {
        return this.c;
    }

    public final int j() {
        return this.z;
    }

    public final int k() {
        return this.a;
    }

    public final int l() {
        return this.l;
    }

    public final String m() {
        return this.i;
    }

    public final String n() {
        return this.n;
    }

    public final long o() {
        return this.b;
    }

    public final String p() {
        return this.g;
    }

    public final String q() {
        return this.q;
    }

    public final int r() {
        return this.f;
    }

    public final long s() {
        return this.u;
    }

    public final long t() {
        return this.v;
    }

    public String toString() {
        int i = this.a;
        long j = this.b;
        boolean z = this.c;
        boolean z2 = this.d;
        long j2 = this.e;
        int i2 = this.f;
        String str = this.g;
        String str2 = this.h;
        String str3 = this.i;
        VideoInfo.ExtractFrom extractFrom = this.j;
        VideoDetailInfo videoDetailInfo = this.k;
        int i3 = this.l;
        String str4 = this.m;
        String str5 = this.n;
        long j3 = this.f659o;
        boolean z3 = this.p;
        String str6 = this.q;
        long j4 = this.r;
        int i4 = this.s;
        boolean z4 = this.t;
        long j5 = this.u;
        long j6 = this.v;
        String str7 = this.w;
        long j7 = this.x;
        long j8 = this.y;
        int i5 = this.z;
        return "PlayInfoProperties(playMode=" + i + ", prebufferedSize=" + j + ", hasPreresolvedUrl=" + z + ", hasBufferedTargetSize=" + z2 + ", contentLength=" + j2 + ", screenMode=" + i2 + ", preloadQuality=" + str + ", downloadUrl=" + str2 + ", playUrl=" + str3 + ", formatFrom=" + extractFrom + ", videoDetailInfo=" + videoDetailInfo + ", playSessionId=" + i3 + ", videoUrl=" + str4 + ", pos=" + str5 + ", bufferDuration=" + j3 + ", isDownloadingWhenStart=" + z3 + ", quality=" + str6 + ", durationFromPrepareTilReady=" + j4 + ", seekTimes=" + i4 + ", hasLogStart=" + z4 + ", seekBarTotalDragBackwardDuration=" + j5 + ", seekBarTotalDragForwardDuration=" + j6 + ", eventStack=" + str7 + ", hasPlayedTime=" + j7 + ", playPosition=" + j8 + ", networkSpeedEstimate=" + i5 + ")";
    }

    public final int u() {
        return this.s;
    }

    public final VideoDetailInfo v() {
        return this.k;
    }

    public final String w() {
        return this.m;
    }

    public final boolean x() {
        return this.p;
    }
}
