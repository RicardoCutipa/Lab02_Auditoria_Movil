package o;
/* loaded from: classes2.dex */
public final class ap1 {
    public final int a;
    public final int b;
    public final String c;

    public ap1(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public static ap1 a(em5 em5Var) {
        String str;
        em5Var.N(2);
        int z = em5Var.z();
        int i = z >> 1;
        int z2 = ((em5Var.z() >> 3) & 31) | ((z & 1) << 5);
        if (i != 4 && i != 5 && i != 7) {
            if (i == 8) {
                str = "hev1";
            } else if (i == 9) {
                str = "avc3";
            } else {
                return null;
            }
        } else {
            str = "dvhe";
        }
        return new ap1(i, z2, str + ".0" + i + ".0" + z2);
    }
}
