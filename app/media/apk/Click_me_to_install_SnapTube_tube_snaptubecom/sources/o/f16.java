package o;
/* loaded from: classes5.dex */
public abstract class f16 {
    public static boolean a(int i) {
        if ((i & (i - 1)) == 0) {
            return true;
        }
        return false;
    }

    public static int b(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }
}
