package o;
/* loaded from: classes3.dex */
public abstract /* synthetic */ class pt2 {
    public static /* synthetic */ int a(int i, int i2) {
        int i3 = i / i2;
        if (i - (i2 * i3) == 0) {
            return i3;
        }
        if ((((i ^ i2) >> 31) | 1) < 0) {
            return i3 - 1;
        }
        return i3;
    }
}
