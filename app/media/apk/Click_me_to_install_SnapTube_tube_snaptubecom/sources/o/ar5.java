package o;

import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes3.dex */
public final class ar5 {
    public final String[] a;

    public ar5(String[] strArr) {
        cr3.f(strArr, "units");
        this.a = strArr;
    }

    public final String[] a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        ar5 ar5Var;
        if (obj instanceof ar5) {
            ar5Var = (ar5) obj;
        } else {
            ar5Var = null;
        }
        if (ar5Var == null) {
            return false;
        }
        String[] strArr = ar5Var.a;
        if (strArr.length != this.a.length) {
            return false;
        }
        for (String str : strArr) {
            if (!ArraysKt___ArraysKt.s(this.a, str)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }
}
