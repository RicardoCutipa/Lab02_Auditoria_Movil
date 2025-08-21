package o;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public final class za0 {
    public static final za0 a = new za0();
    public static final List b;

    static {
        ArrayList arrayList = new ArrayList();
        b = arrayList;
        arrayList.add(new xq5());
    }

    public final ya0 a(String str) {
        Object obj;
        cr3.f(str, "url");
        Iterator it2 = b.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((ya0) obj).a(str)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (ya0) obj;
    }
}
