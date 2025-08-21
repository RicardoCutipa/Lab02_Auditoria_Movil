package o;

import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
/* loaded from: classes3.dex */
public abstract class z34 {
    public static final List b(List list, final vu2 vu2Var) {
        Stream parallelStream;
        Stream map;
        Collector list2;
        Object collect;
        cr3.f(list, "<this>");
        cr3.f(vu2Var, "mapper");
        if (Build.VERSION.SDK_INT >= 24) {
            parallelStream = list.parallelStream();
            map = parallelStream.map(new Function() { // from class: o.y34
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    Object c;
                    c = z34.c(vu2.this, obj);
                    return c;
                }
            });
            list2 = Collectors.toList();
            collect = map.collect(list2);
            cr3.e(collect, "{\n    parallelStream().m…llectors.toList<R>())\n  }");
            return (List) collect;
        }
        ArrayList arrayList = new ArrayList(wu0.t(list, 10));
        for (Object obj : list) {
            arrayList.add(vu2Var.invoke(obj));
        }
        return arrayList;
    }

    public static final Object c(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return vu2Var.invoke(obj);
    }
}
