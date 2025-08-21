package o;

import android.view.ViewGroup;
import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public final class qb {
    public static final a m = new a(null);
    public final ViewGroup a;
    public final String b;
    public PubnativeAdModel c;
    public long d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public qb(ViewGroup viewGroup, String str, PubnativeAdModel pubnativeAdModel, long j, boolean z, boolean z2, int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = viewGroup;
        this.b = str;
        this.c = pubnativeAdModel;
        this.d = j;
        this.e = z;
        this.f = z2;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = i5;
        this.l = i6;
    }

    public final int a() {
        return this.k;
    }

    public final int b() {
        return this.l;
    }

    public final PubnativeAdModel c() {
        return this.c;
    }

    public final boolean d() {
        return this.f;
    }

    public final int e() {
        return this.j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qb)) {
            return false;
        }
        qb qbVar = (qb) obj;
        if (cr3.a(this.a, qbVar.a) && cr3.a(this.b, qbVar.b) && cr3.a(this.c, qbVar.c) && this.d == qbVar.d && this.e == qbVar.e && this.f == qbVar.f && this.g == qbVar.g && this.h == qbVar.h && this.i == qbVar.i && this.j == qbVar.j && this.k == qbVar.k && this.l == qbVar.l) {
            return true;
        }
        return false;
    }

    public final int f() {
        return this.i;
    }

    public final int g() {
        return this.g;
    }

    public final int h() {
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode;
        int hashCode2;
        ViewGroup viewGroup = this.a;
        int i = 0;
        if (viewGroup == null) {
            hashCode = 0;
        } else {
            hashCode = viewGroup.hashCode();
        }
        int i2 = hashCode * 31;
        String str = this.b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        PubnativeAdModel pubnativeAdModel = this.c;
        if (pubnativeAdModel != null) {
            i = pubnativeAdModel.hashCode();
        }
        int a2 = (((i3 + i) * 31) + gq5.a(this.d)) * 31;
        boolean z = this.e;
        int i4 = 1;
        int i5 = z;
        if (z != 0) {
            i5 = 1;
        }
        int i6 = (a2 + i5) * 31;
        boolean z2 = this.f;
        if (!z2) {
            i4 = z2 ? 1 : 0;
        }
        return ((((((((((((i6 + i4) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + this.l;
    }

    public final String i() {
        return this.b;
    }

    public final long j() {
        return this.d;
    }

    public final boolean k() {
        return this.e;
    }

    public final ViewGroup l() {
        return this.a;
    }

    public final void m(PubnativeAdModel pubnativeAdModel) {
        this.c = pubnativeAdModel;
    }

    public String toString() {
        ViewGroup viewGroup = this.a;
        String str = this.b;
        PubnativeAdModel pubnativeAdModel = this.c;
        long j = this.d;
        boolean z = this.e;
        boolean z2 = this.f;
        int i = this.g;
        int i2 = this.h;
        int i3 = this.i;
        int i4 = this.j;
        int i5 = this.k;
        int i6 = this.l;
        return "AdRendererParams(view=" + viewGroup + ", placementId=" + str + ", data=" + pubnativeAdModel + ", renderTimeout=" + j + ", shouldTrack=" + z + ", enableRenderProgressView=" + z2 + ", marginStart=" + i + ", marginTop=" + i2 + ", marginEnd=" + i3 + ", marginBottom=" + i4 + ", bannerContentWidth=" + i5 + ", bannerRadius=" + i6 + ")";
    }

    public /* synthetic */ qb(ViewGroup viewGroup, String str, PubnativeAdModel pubnativeAdModel, long j, boolean z, boolean z2, int i, int i2, int i3, int i4, int i5, int i6, int i7, nf1 nf1Var) {
        this(viewGroup, str, (i7 & 4) != 0 ? null : pubnativeAdModel, (i7 & 8) != 0 ? -1L : j, (i7 & 16) != 0 ? true : z, (i7 & 32) != 0 ? true : z2, (i7 & 64) != 0 ? 0 : i, (i7 & 128) != 0 ? 0 : i2, (i7 & 256) != 0 ? 0 : i3, (i7 & 512) != 0 ? 0 : i4, (i7 & 1024) != 0 ? 0 : i5, (i7 & 2048) != 0 ? 0 : i6);
    }

    public qb(ViewGroup viewGroup, String str, PubnativeAdModel pubnativeAdModel, int i, int i2, int i3, int i4, int i5, int i6) {
        this(viewGroup, str, pubnativeAdModel, -1L, true, true, i, i2, i3, i4, i5, i6);
    }
}
