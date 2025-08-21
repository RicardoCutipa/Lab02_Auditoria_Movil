package o;

import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.IOException;
import java.net.CookieHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o.p51;
/* loaded from: classes5.dex */
public final class ys3 implements q51 {
    public final CookieHandler c;

    public ys3(CookieHandler cookieHandler) {
        cr3.f(cookieHandler, "cookieHandler");
        this.c = cookieHandler;
    }

    public final List a(m73 m73Var, String str) {
        String str2;
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i = 0;
        while (i < length) {
            int q = si8.q(str, ";,", i, length);
            int p = si8.p(str, '=', i, q);
            String Z = si8.Z(str, i, p);
            if (!wq7.M(Z, "$", false, 2, null)) {
                if (p < q) {
                    str2 = si8.Z(str, p + 1, q);
                } else {
                    str2 = "";
                }
                if (wq7.M(str2, "\"", false, 2, null) && wq7.w(str2, "\"", false, 2, null)) {
                    str2 = str2.substring(1, str2.length() - 1);
                    cr3.e(str2, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                arrayList.add(new p51.a().g(Z).j(str2).b(m73Var.i()).a());
            }
            i = q + 1;
        }
        return arrayList;
    }

    @Override // o.q51
    public List loadForRequest(m73 m73Var) {
        cr3.f(m73Var, "url");
        try {
            Map<String, List<String>> map = this.c.get(m73Var.x(), kotlin.collections.d.g());
            cr3.e(map, "cookieHeaders");
            ArrayList arrayList = null;
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (wq7.x(HttpHeader.KEY_COOKIE, key, true) || wq7.x("Cookie2", key, true)) {
                    cr3.e(value, "value");
                    if (!value.isEmpty()) {
                        for (String str : value) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            cr3.e(str, "header");
                            arrayList.addAll(a(m73Var, str));
                        }
                    }
                }
            }
            if (arrayList != null) {
                List unmodifiableList = Collections.unmodifiableList(arrayList);
                cr3.e(unmodifiableList, "{\n      Collections.unmo…fiableList(cookies)\n    }");
                return unmodifiableList;
            }
            return vu0.j();
        } catch (IOException e) {
            cr5 g = cr5.a.g();
            m73 v = m73Var.v("/...");
            cr3.c(v);
            g.k(cr3.o("Loading cookies failed for ", v), 5, e);
            return vu0.j();
        }
    }

    @Override // o.q51
    public void saveFromResponse(m73 m73Var, List list) {
        cr3.f(m73Var, "url");
        cr3.f(list, "cookies");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(wq3.a((p51) it2.next(), true));
        }
        try {
            this.c.put(m73Var.x(), di4.e(ca8.a(HttpHeader.RESPONSE_KEY_COOKIE, arrayList)));
        } catch (IOException e) {
            cr5 g = cr5.a.g();
            m73 v = m73Var.v("/...");
            cr3.c(v);
            g.k(cr3.o("Saving cookies failed for ", v), 5, e);
        }
    }
}
