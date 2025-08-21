package o;
/* loaded from: classes2.dex */
public abstract class xb2 {
    public static int a(mb2 mb2Var, byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            int a = mb2Var.a(bArr, i + i3, i2 - i3);
            if (a == -1) {
                break;
            }
            i3 += a;
        }
        return i3;
    }
}
