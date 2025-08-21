package o;

import java.lang.reflect.Field;
/* loaded from: classes3.dex */
public abstract class p8 {
    public static final Object b(Object obj, String str) {
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
