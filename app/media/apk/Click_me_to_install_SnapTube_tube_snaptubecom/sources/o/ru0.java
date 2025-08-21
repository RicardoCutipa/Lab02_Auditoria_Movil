package o;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
/* loaded from: classes4.dex */
public class ru0 {
    public static List a(List list) {
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public static int b(Collection collection) {
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    public static boolean c(Collection collection) {
        if (collection != null && !collection.isEmpty()) {
            return false;
        }
        return true;
    }
}
