package o;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
/* loaded from: classes5.dex */
public class cv0 extends bv0 {
    public static List K(Iterable iterable, Class cls) {
        cr3.f(iterable, "<this>");
        cr3.f(cls, "klass");
        return (List) L(iterable, new ArrayList(), cls);
    }

    public static final Collection L(Iterable iterable, Collection collection, Class cls) {
        cr3.f(iterable, "<this>");
        cr3.f(collection, "destination");
        cr3.f(cls, "klass");
        for (Object obj : iterable) {
            if (cls.isInstance(obj)) {
                collection.add(obj);
            }
        }
        return collection;
    }

    public static void M(List list) {
        cr3.f(list, "<this>");
        Collections.reverse(list);
    }
}
