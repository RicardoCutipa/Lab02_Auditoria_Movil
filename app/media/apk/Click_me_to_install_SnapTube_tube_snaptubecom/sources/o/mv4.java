package o;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public class mv4 extends x36 {
    public static final Comparator b = new a();

    /* loaded from: classes4.dex */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(ql5 ql5Var, ql5 ql5Var2) {
            Integer num = (Integer) ql5Var.b;
            Integer num2 = (Integer) ql5Var2.b;
            if (num == null && num2 == null) {
                return 0;
            }
            if (num == null) {
                return 1;
            }
            if (num2 == null) {
                return -1;
            }
            if (num.intValue() < num2.intValue()) {
                return 1;
            }
            if (num.equals(num2)) {
                return 0;
            }
            return -1;
        }
    }

    @Override // o.x36
    public List c() {
        Map f = wp2.f();
        List<ql5> d = d(f);
        f.clear();
        e(d);
        ArrayList arrayList = new ArrayList(d.size());
        for (ql5 ql5Var : d) {
            arrayList.add((String) ql5Var.a);
        }
        return arrayList;
    }

    public final List d(Map map) {
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        for (String str : x36.a) {
            arrayList.add(new ql5(str, (Integer) map.get(str)));
            map.remove(str);
        }
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new ql5((String) entry.getKey(), (Integer) entry.getValue()));
        }
        return arrayList;
    }

    public final void e(List list) {
        Collections.sort(list, b);
    }
}
