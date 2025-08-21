package o;

import android.util.SparseArray;
import java.util.List;
/* loaded from: classes3.dex */
public final class ln3 {
    public final int a;
    public final List b;
    public final SparseArray c;

    public ln3(int i, List list, SparseArray sparseArray) {
        cr3.f(list, "insertAdPosList");
        cr3.f(sparseArray, "placementIdMap");
        this.a = i;
        this.b = list;
        this.c = sparseArray;
    }

    public final List a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final SparseArray c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ln3)) {
            return false;
        }
        ln3 ln3Var = (ln3) obj;
        if (this.a == ln3Var.a && cr3.a(this.b, ln3Var.b) && cr3.a(this.c, ln3Var.c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        int i = this.a;
        List list = this.b;
        SparseArray sparseArray = this.c;
        return "InsertAdPositionInfo(lastIndex=" + i + ", insertAdPosList=" + list + ", placementIdMap=" + sparseArray + ")";
    }
}
