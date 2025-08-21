package r4;

import java.util.Arrays;
/* compiled from: _ArraysJvm.kt */
/* loaded from: classes.dex */
public class d extends u1.a {
    public static final <T> T[] T(T[] tArr, T[] tArr2) {
        y4.f.f(tArr2, "elements");
        int length = tArr.length;
        int length2 = tArr2.length;
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, length + length2);
        System.arraycopy(tArr2, 0, tArr3, length, length2);
        y4.f.c(tArr3);
        return tArr3;
    }
}
