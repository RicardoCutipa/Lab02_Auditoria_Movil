package com.bytedance.adsdk.EW.NP.oA.EW;
/* loaded from: classes.dex */
public class lc {
    private static Object EW(int i, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(i > number.intValue());
        } else if (number instanceof Long) {
            return Boolean.valueOf(((long) i) > number.longValue());
        } else if (number instanceof Float) {
            return Boolean.valueOf(((float) i) > number.floatValue());
        } else if (number instanceof Double) {
            return Boolean.valueOf(((double) i) > number.doubleValue());
        } else {
            throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
        }
    }

    private static Object EW(long j, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(j > ((long) number.intValue()));
        } else if (number instanceof Long) {
            return Boolean.valueOf(j > number.longValue());
        } else if (number instanceof Float) {
            return Boolean.valueOf(((float) j) > number.floatValue());
        } else if (number instanceof Double) {
            return Boolean.valueOf(((double) j) > number.doubleValue());
        } else {
            throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
        }
    }

    private static Object EW(float f, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(f > ((float) number.intValue()));
        } else if (number instanceof Long) {
            return Boolean.valueOf(f > ((float) number.longValue()));
        } else if (number instanceof Float) {
            return Boolean.valueOf(f > number.floatValue());
        } else if (number instanceof Double) {
            return Boolean.valueOf(((double) f) > number.doubleValue());
        } else {
            throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
        }
    }

    private static Object EW(double d, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(d > ((double) number.intValue()));
        } else if (number instanceof Long) {
            return Boolean.valueOf(d > ((double) number.longValue()));
        } else if (number instanceof Float) {
            return Boolean.valueOf(d > ((double) number.floatValue()));
        } else if (number instanceof Double) {
            return Boolean.valueOf(d > number.doubleValue());
        } else {
            throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
        }
    }

    public static Object EW(Object obj, Number number) {
        if (!(obj instanceof Integer) && !(obj instanceof Short) && !(obj instanceof Byte)) {
            if (obj instanceof Long) {
                return EW(((Long) obj).longValue(), number);
            }
            if (obj instanceof Float) {
                return EW(((Float) obj).floatValue(), number);
            }
            if (obj instanceof Double) {
                return EW(((Double) obj).doubleValue(), number);
            }
            if (obj instanceof String) {
                try {
                    return EW(Float.parseFloat((String) obj), number);
                } catch (NumberFormatException unused) {
                    throw new UnsupportedOperationException(obj.getClass().getName() + "This type of addition operation is not supported");
                }
            }
            throw new UnsupportedOperationException(obj.getClass().getName() + "This type of addition operation is not supported");
        }
        return EW(((Number) obj).intValue(), number);
    }
}
