package o;

import java.util.Arrays;
import java.util.logging.Logger;
/* loaded from: classes5.dex */
public abstract class xx7 {
    public static final /* synthetic */ void a(ix7 ix7Var, ty7 ty7Var, String str) {
        c(ix7Var, ty7Var, str);
    }

    public static final String b(long j) {
        String str;
        if (j <= -999500000) {
            str = ((j - 500000000) / 1000000000) + " s ";
        } else if (j <= -999500) {
            str = ((j - 500000) / 1000000) + " ms";
        } else if (j <= 0) {
            str = ((j - 500) / 1000) + " µs";
        } else if (j < 999500) {
            str = ((j + 500) / 1000) + " µs";
        } else if (j < 999500000) {
            str = ((j + 500000) / 1000000) + " ms";
        } else {
            str = ((j + 500000000) / 1000000000) + " s ";
        }
        zp7 zp7Var = zp7.a;
        String format = String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
        cr3.e(format, "format(format, *args)");
        return format;
    }

    public static final void c(ix7 ix7Var, ty7 ty7Var, String str) {
        Logger a = yy7.h.a();
        StringBuilder sb = new StringBuilder();
        sb.append(ty7Var.f());
        sb.append(' ');
        zp7 zp7Var = zp7.a;
        String format = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        cr3.e(format, "format(format, *args)");
        sb.append(format);
        sb.append(": ");
        sb.append(ix7Var.b());
        a.fine(sb.toString());
    }
}
