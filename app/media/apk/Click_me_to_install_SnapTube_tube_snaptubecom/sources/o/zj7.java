package o;

import java.util.List;
/* loaded from: classes3.dex */
public abstract class zj7 {
    public static final List a = vu0.m(5, 3, 4, 7, 8);

    public static final int a(boolean z, boolean z2) {
        if (z2) {
            return 6;
        }
        if (z) {
            return 5;
        }
        return 1;
    }

    public static final int b(int i) {
        if (c(i)) {
            return 1252;
        }
        if (i == 6) {
            return 1253;
        }
        return 1261;
    }

    public static final boolean c(int i) {
        return a.contains(Integer.valueOf(i));
    }
}
