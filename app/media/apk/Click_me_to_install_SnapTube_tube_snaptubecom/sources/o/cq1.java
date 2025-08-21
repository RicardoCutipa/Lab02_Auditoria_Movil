package o;

import com.snaptube.extractor.pluginlib.models.Format;
import o.zr1;
/* loaded from: classes3.dex */
public class cq1 {
    public static zr1 a(String str, boolean z, boolean z2, boolean z3, Format format) {
        return c(z, z2, z3, d(str, format));
    }

    public static zr1 b(String str, boolean z, boolean z2, boolean z3, Format format, int i) {
        return c(z, z2, z3, d(str, format) + "_" + i);
    }

    public static zr1 c(boolean z, boolean z2, boolean z3, String str) {
        return new zr1.a().l(str).p(z).j(z2).n(z3).i();
    }

    public static String d(String str, Format format) {
        if (str != null) {
            return q99.v(str, format);
        }
        return str;
    }
}
