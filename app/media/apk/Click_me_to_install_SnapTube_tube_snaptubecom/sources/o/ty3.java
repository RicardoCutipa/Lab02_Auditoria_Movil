package o;
/* loaded from: classes3.dex */
public class ty3 {
    public static RuntimeException a() {
        IllegalStateException illegalStateException = new IllegalStateException("FAILED ASSERTION");
        illegalStateException.printStackTrace(System.err);
        throw illegalStateException;
    }

    public static int b(int i, int i2) {
        int i3;
        if (i <= 57) {
            i3 = i - 48;
            if (i3 < 0) {
                return -1;
            }
        } else if (i <= 70) {
            if (65 <= i) {
                i3 = i - 55;
            } else {
                return -1;
            }
        } else if (i <= 102 && 97 <= i) {
            i3 = i - 87;
        } else {
            return -1;
        }
        return i3 | (i2 << 4);
    }
}
