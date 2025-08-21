package androidx.lifecycle;

import androidx.lifecycle.e;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
/* compiled from: ClassesInfoCache.java */
/* loaded from: classes.dex */
public final class a {
    public static void a(List<b> list, g gVar, e.b bVar, Object obj) {
        int size;
        if (list != null && list.size() - 1 >= 0) {
            b bVar2 = list.get(size);
            bVar2.getClass();
            try {
                bVar2.getClass();
                bVar2.getClass();
                throw null;
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e6) {
                throw new RuntimeException("Failed to call observer method", e6.getCause());
            }
        }
    }
}
