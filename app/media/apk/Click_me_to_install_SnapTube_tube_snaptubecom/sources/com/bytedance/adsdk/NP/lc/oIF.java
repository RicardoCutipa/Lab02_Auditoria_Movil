package com.bytedance.adsdk.NP.lc;

import android.util.Pair;
import com.bytedance.component.sdk.annotation.RestrictTo;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class oIF<T> {
    T EW;
    T NP;

    private static boolean NP(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void EW(T t, T t2) {
        this.EW = t;
        this.NP = t2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        if (!NP(pair.first, this.EW) || !NP(pair.second, this.NP)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode;
        T t = this.EW;
        int i = 0;
        if (t == null) {
            hashCode = 0;
        } else {
            hashCode = t.hashCode();
        }
        T t2 = this.NP;
        if (t2 != null) {
            i = t2.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        return "Pair{" + this.EW + " " + this.NP + "}";
    }
}
