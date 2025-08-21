package o;

import com.snaptube.ad.mediation.repository.RedundancyType;
/* loaded from: classes3.dex */
public final class ub {
    public final RedundancyType a;
    public final int b;
    public final float c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public ub() {
        this(null, 0, 0.0f, 0, false, false, false, 127, null);
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.d;
    }

    public final float c() {
        return this.c;
    }

    public final RedundancyType d() {
        return this.a;
    }

    public final boolean e() {
        return this.g;
    }

    public final boolean f() {
        return this.f;
    }

    public final boolean g() {
        return this.e;
    }

    public ub(RedundancyType redundancyType, int i, float f, int i2, boolean z, boolean z2, boolean z3) {
        cr3.f(redundancyType, "redundancy");
        this.a = redundancyType;
        this.b = i;
        this.c = f;
        this.d = i2;
        this.e = z;
        this.f = z2;
        this.g = z3;
    }

    public /* synthetic */ ub(RedundancyType redundancyType, int i, float f, int i2, boolean z, boolean z2, boolean z3, int i3, nf1 nf1Var) {
        this((i3 & 1) != 0 ? RedundancyType.SINGLE_FILL_PER_SOURCE : redundancyType, (i3 & 2) != 0 ? 1 : i, (i3 & 4) != 0 ? 1.0f : f, (i3 & 8) != 0 ? 2 : i2, (i3 & 16) != 0 ? false : z, (i3 & 32) == 0 ? z2 : true, (i3 & 64) != 0 ? false : z3);
    }
}
