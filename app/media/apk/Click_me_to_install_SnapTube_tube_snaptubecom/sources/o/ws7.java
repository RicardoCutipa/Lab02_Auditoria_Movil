package o;

import java.util.List;
/* loaded from: classes4.dex */
public final class ws7 {
    public final boolean a;
    public final boolean b;
    public final List c;

    public ws7() {
        this(false, false, null, 7, null);
    }

    public final boolean a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ws7) {
                ws7 ws7Var = (ws7) obj;
                if (this.a != ws7Var.a || this.b != ws7Var.b || !cr3.a(this.c, ws7Var.c)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        int i;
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
        List list = this.c;
        if (list != null) {
            i = list.hashCode();
        } else {
            i = 0;
        }
        return i4 + i;
    }

    public String toString() {
        return "SupervisorConfig(enable=" + this.a + ", autoCreate=" + this.b + ", lruKillerWhiteList=" + this.c + ")";
    }

    public ws7(boolean z, boolean z2, List list) {
        cr3.f(list, "lruKillerWhiteList");
        this.a = z;
        this.b = z2;
        this.c = list;
    }

    public /* synthetic */ ws7(boolean z, boolean z2, List list, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? vu0.j() : list);
    }
}
