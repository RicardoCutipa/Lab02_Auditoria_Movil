package o;

import com.mobiuspace.youtube.ump.proto.MediaHeader;
/* loaded from: classes4.dex */
public class qc8 {
    public static final int[] e = new int[8];
    public final rc8 a;
    public int b;
    public a c;
    public int d = 0;

    /* loaded from: classes4.dex */
    public interface a {
        void a(String str);

        void b(MediaHeader mediaHeader);
    }

    static {
        int i = 0;
        while (true) {
            int[] iArr = e;
            if (i < iArr.length) {
                iArr[i] = (1 << i) - 1;
                i++;
            } else {
                return;
            }
        }
    }

    public qc8(rc8 rc8Var) {
        this.a = rc8Var;
    }

    public void a() {
        this.b = 0;
    }

    public final boolean b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            return true;
        }
        return false;
    }

    public final int d() {
        byte[] bArr = new byte[1];
        this.a.read(bArr, 0, 1);
        return mo0.a(bArr[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0068 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int e(byte[] r7, int r8, int r9) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.qc8.e(byte[], int, int):int");
    }

    public final MediaHeader f(int i) {
        return MediaHeader.ADAPTER.decode(h(i));
    }

    public final int g() {
        return k();
    }

    public final byte[] h(int i) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int read = this.a.read(bArr, i2, i - i2);
            if (read == -1) {
                break;
            }
            i2 += read;
        }
        return bArr;
    }

    public final int i() {
        return k();
    }

    public final int j() {
        return k();
    }

    public final int k() {
        int i;
        int i2;
        int i3;
        int d = d();
        if (d < 0) {
            return -1;
        }
        int a2 = hm5.a(d);
        if (a2 != 5) {
            i = 8 - a2;
            int[] iArr = e;
            if (i < iArr.length) {
                i3 = iArr[i];
            } else {
                i3 = (1 << i) - 1;
            }
            i2 = d & i3;
        } else {
            i = 0;
            i2 = 0;
        }
        for (int i4 = 1; i4 < a2; i4++) {
            i2 |= d() << i;
            i += 8;
        }
        return i2;
    }

    public void l(a aVar) {
        this.c = aVar;
    }

    public final void c(String str) {
    }
}
