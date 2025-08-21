package o;

import java.lang.reflect.Array;
/* loaded from: classes4.dex */
public class qt {
    public static Object[] a(Object[] objArr, Object[] objArr2) {
        Object[] b = b(objArr, 0, objArr.length + objArr2.length);
        System.arraycopy(objArr2, 0, b, objArr.length, objArr2.length);
        return b;
    }

    public static Object[] b(Object[] objArr, int i, int i2) {
        int length = objArr.length;
        if (i <= i2) {
            if (i >= 0 && i <= length) {
                int i3 = i2 - i;
                int min = Math.min(i3, length - i);
                Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i3);
                System.arraycopy(objArr, i, objArr2, 0, min);
                return objArr2;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        throw new IllegalArgumentException();
    }
}
