package r4;
/* compiled from: _Arrays.kt */
/* loaded from: classes.dex */
public class e extends d {
    public static final boolean U(Object obj, Object[] objArr) {
        int i6;
        y4.f.f(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length;
            i6 = 0;
            while (i6 < length) {
                if (objArr[i6] == null) {
                    break;
                }
                i6++;
            }
            i6 = -1;
        } else {
            int length2 = objArr.length;
            for (int i7 = 0; i7 < length2; i7++) {
                if (y4.f.a(obj, objArr[i7])) {
                    i6 = i7;
                    break;
                }
            }
            i6 = -1;
        }
        if (i6 < 0) {
            return false;
        }
        return true;
    }
}
