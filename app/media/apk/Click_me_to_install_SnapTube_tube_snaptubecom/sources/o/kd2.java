package o;
/* loaded from: classes4.dex */
public final class kd2 {
    public static final kd2 a = new kd2();

    public static final int a(int i) {
        if (i < 70) {
            return i + 5;
        }
        if (i < 90) {
            return i + 3;
        }
        if (i < 95) {
            return i + 1;
        }
        return 99;
    }

    public static final int b(int i, int i2) {
        if (i == 0 && i2 > 0) {
            return a(i2);
        }
        if (i == 0 && i2 == 0) {
            return 1;
        }
        return i;
    }
}
