package o;

import coil.size.OriginalSize;
import coil.size.PixelSize;
import coil.size.Scale;
import coil.size.Size;
import kotlin.NoWhenBranchMatchedException;
import okio.ByteString;
/* loaded from: classes.dex */
public final class je1 {
    public static final je1 a = new je1();
    public static final ByteString b;
    public static final ByteString c;
    public static final ByteString d;
    public static final ByteString e;
    public static final ByteString f;
    public static final ByteString g;
    public static final ByteString h;
    public static final ByteString i;
    public static final ByteString j;

    /* loaded from: classes.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Scale.values().length];
            iArr[Scale.FILL.ordinal()] = 1;
            iArr[Scale.FIT.ordinal()] = 2;
            a = iArr;
        }
    }

    static {
        ByteString.a aVar = ByteString.Companion;
        b = aVar.d("GIF87a");
        c = aVar.d("GIF89a");
        d = aVar.d("RIFF");
        e = aVar.d("WEBP");
        f = aVar.d("VP8X");
        g = aVar.d("ftyp");
        h = aVar.d("msf1");
        i = aVar.d("hevc");
        j = aVar.d("hevx");
    }

    public static final int a(int i2, int i3, int i4, int i5, Scale scale) {
        cr3.f(scale, "scale");
        int c2 = tb6.c(Integer.highestOneBit(i2 / i4), 1);
        int c3 = tb6.c(Integer.highestOneBit(i3 / i5), 1);
        int i6 = a.a[scale.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                return Math.max(c2, c3);
            }
            throw new NoWhenBranchMatchedException();
        }
        return Math.min(c2, c3);
    }

    public static final PixelSize b(int i2, int i3, Size size, Scale scale) {
        cr3.f(size, "dstSize");
        cr3.f(scale, "scale");
        if (size instanceof OriginalSize) {
            return new PixelSize(i2, i3);
        }
        if (size instanceof PixelSize) {
            PixelSize pixelSize = (PixelSize) size;
            double d2 = d(i2, i3, pixelSize.getWidth(), pixelSize.getHeight(), scale);
            return new PixelSize(bj4.a(i2 * d2), bj4.a(d2 * i3));
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final double c(double d2, double d3, double d4, double d5, Scale scale) {
        cr3.f(scale, "scale");
        double d6 = d4 / d2;
        double d7 = d5 / d3;
        int i2 = a.a[scale.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                return Math.min(d6, d7);
            }
            throw new NoWhenBranchMatchedException();
        }
        return Math.max(d6, d7);
    }

    public static final double d(int i2, int i3, int i4, int i5, Scale scale) {
        cr3.f(scale, "scale");
        double d2 = i4 / i2;
        double d3 = i5 / i3;
        int i6 = a.a[scale.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                return Math.min(d2, d3);
            }
            throw new NoWhenBranchMatchedException();
        }
        return Math.max(d2, d3);
    }

    public static final boolean e(ud0 ud0Var) {
        cr3.f(ud0Var, "source");
        if (h(ud0Var) && (ud0Var.p(8L, h) || ud0Var.p(8L, i) || ud0Var.p(8L, j))) {
            return true;
        }
        return false;
    }

    public static final boolean f(ud0 ud0Var) {
        cr3.f(ud0Var, "source");
        if (i(ud0Var) && ud0Var.p(12L, f) && ud0Var.request(17L) && ((byte) (ud0Var.A().m(16L) & 2)) > 0) {
            return true;
        }
        return false;
    }

    public static final boolean g(ud0 ud0Var) {
        cr3.f(ud0Var, "source");
        if (!ud0Var.p(0L, c) && !ud0Var.p(0L, b)) {
            return false;
        }
        return true;
    }

    public static final boolean h(ud0 ud0Var) {
        cr3.f(ud0Var, "source");
        return ud0Var.p(4L, g);
    }

    public static final boolean i(ud0 ud0Var) {
        cr3.f(ud0Var, "source");
        if (ud0Var.p(0L, d) && ud0Var.p(8L, e)) {
            return true;
        }
        return false;
    }
}
