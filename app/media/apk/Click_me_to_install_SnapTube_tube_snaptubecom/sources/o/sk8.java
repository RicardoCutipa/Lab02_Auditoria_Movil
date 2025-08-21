package o;

import com.chad.library.adapter.base.entity.MultiItemEntity;
/* loaded from: classes2.dex */
public final class sk8 implements MultiItemEntity {
    public static final a d = new a(null);
    public final km7 a;
    public final int b;
    public final int c;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public sk8(km7 km7Var, int i, int i2) {
        cr3.f(km7Var, "selectStMultiSelector");
        this.a = km7Var;
        this.b = i;
        this.c = i2;
    }

    public final km7 a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sk8)) {
            return false;
        }
        sk8 sk8Var = (sk8) obj;
        if (cr3.a(this.a, sk8Var.a) && this.b == sk8Var.b && this.c == sk8Var.c) {
            return true;
        }
        return false;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.c;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + this.c;
    }

    public String toString() {
        km7 km7Var = this.a;
        int i = this.b;
        int i2 = this.c;
        return "VaultSelectAllStatus(selectStMultiSelector=" + km7Var + ", totalCount=" + i + ", itemType=" + i2 + ")";
    }

    public /* synthetic */ sk8(km7 km7Var, int i, int i2, int i3, nf1 nf1Var) {
        this(km7Var, i, (i3 & 4) != 0 ? 8000 : i2);
    }
}
