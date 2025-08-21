package o;

import com.snappea.hypercontent_parser.Util;
import com.snappea.hypercontent_parser.impl.NormalContent;
import com.snappea.hypercontent_parser.impl.TagContent;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public final class z73 {
    public static final z73 a = new z73();

    public List a(String str) {
        y73 a2;
        cr3.g(str, "hyperContentStr");
        Util util = Util.a;
        if (!util.a(str)) {
            return uu0.d(new NormalContent(str));
        }
        List<String> e = util.e(str);
        ArrayList arrayList = new ArrayList(wu0.t(e, 10));
        for (String str2 : e) {
            if (Util.a.d(str2)) {
                a2 = TagContent.d.a().a(str2);
                if (a2 == null) {
                    a2 = new ld8(str2);
                }
            } else {
                a2 = NormalContent.c.a().a(str2);
                if (a2 == null) {
                    a2 = new ld8(str2);
                }
            }
            arrayList.add(a2);
        }
        return arrayList;
    }

    public String b(String str) {
        cr3.g(str, "hyperContentStr");
        StringBuilder sb = new StringBuilder();
        for (y73 y73Var : a(str)) {
            sb.append(y73Var.a());
        }
        String sb2 = sb.toString();
        cr3.b(sb2, "sb.toString()");
        return sb2;
    }
}
