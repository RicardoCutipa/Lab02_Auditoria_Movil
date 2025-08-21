package n1;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public abstract class o2 implements Serializable, Iterable<Byte> {

    /* renamed from: b  reason: collision with root package name */
    public static final r2 f2978b = new r2(l3.f2929b);

    /* renamed from: c  reason: collision with root package name */
    public static final q2 f2979c;

    /* renamed from: a  reason: collision with root package name */
    public int f2980a = 0;

    static {
        q2 q2Var;
        if (i2.a()) {
            q2Var = new q2(1, 0);
        } else {
            q2Var = new q2(0, 0);
        }
        f2979c = q2Var;
    }

    public static r2 l(byte[] bArr, int i6, int i7) {
        byte[] bArr2;
        int i8 = i6 + i7;
        p(i6, i8, bArr.length);
        switch (f2979c.f3005b) {
            case 0:
                bArr2 = Arrays.copyOfRange(bArr, i6, i8);
                break;
            default:
                byte[] bArr3 = new byte[i7];
                System.arraycopy(bArr, i6, bArr3, 0, i7);
                bArr2 = bArr3;
                break;
        }
        return new r2(bArr2);
    }

    public static int p(int i6, int i7, int i8) {
        int i9 = i7 - i6;
        if ((i6 | i7 | i9 | (i8 - i7)) < 0) {
            if (i6 >= 0) {
                if (i7 < i6) {
                    StringBuilder sb = new StringBuilder(66);
                    sb.append("Beginning index larger than ending index: ");
                    sb.append(i6);
                    sb.append(", ");
                    sb.append(i7);
                    throw new IndexOutOfBoundsException(sb.toString());
                }
                StringBuilder sb2 = new StringBuilder(37);
                sb2.append("End index: ");
                sb2.append(i7);
                sb2.append(" >= ");
                sb2.append(i8);
                throw new IndexOutOfBoundsException(sb2.toString());
            }
            StringBuilder sb3 = new StringBuilder(32);
            sb3.append("Beginning index: ");
            sb3.append(i6);
            sb3.append(" < 0");
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        return i9;
    }

    public abstract boolean equals(Object obj);

    public abstract byte h(int i6);

    public final int hashCode() {
        int i6 = this.f2980a;
        if (i6 == 0) {
            int n6 = n();
            i6 = i(n6, n6);
            if (i6 == 0) {
                i6 = 1;
            }
            this.f2980a = i6;
        }
        return i6;
    }

    public abstract int i(int i6, int i7);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new n2(this);
    }

    public abstract String j(Charset charset);

    public abstract r2 k();

    public abstract void m(a2.a aVar);

    public abstract int n();

    public abstract byte o(int i6);

    public abstract boolean q();

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(n());
        if (n() <= 50) {
            concat = u1.a.G(this);
        } else {
            concat = String.valueOf(u1.a.G(k())).concat("...");
        }
        objArr[2] = concat;
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }
}
