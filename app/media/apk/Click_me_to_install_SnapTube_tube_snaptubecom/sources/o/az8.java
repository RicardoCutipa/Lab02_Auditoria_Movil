package o;

import o.qd0;
/* loaded from: classes5.dex */
public final class az8 {
    public static final az8 a = new az8();

    public final String a(int i) {
        if (i >= 1000 && i < 5000) {
            if ((1004 <= i && i < 1007) || (1015 <= i && i < 3000)) {
                return "Code " + i + " is reserved and may not be used.";
            }
            return null;
        }
        return cr3.o("Code must be in range [1000,5000): ", Integer.valueOf(i));
    }

    public final void b(qd0.c cVar, byte[] bArr) {
        cr3.f(cVar, "cursor");
        cr3.f(bArr, "key");
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = cVar.e;
            int i2 = cVar.f;
            int i3 = cVar.g;
            if (bArr2 != null) {
                while (i2 < i3) {
                    int i4 = i % length;
                    bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                    i2++;
                    i = i4 + 1;
                }
            }
        } while (cVar.b() != -1);
    }

    public final void c(int i) {
        String a2 = a(i);
        if (a2 == null) {
            return;
        }
        cr3.c(a2);
        throw new IllegalArgumentException(a2.toString());
    }
}
