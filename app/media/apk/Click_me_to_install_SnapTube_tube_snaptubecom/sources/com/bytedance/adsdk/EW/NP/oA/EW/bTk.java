package com.bytedance.adsdk.EW.NP.oA.EW;
/* loaded from: classes.dex */
public class bTk {
    private static Object EW(int i, Number number) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return Long.valueOf(i % number.longValue());
            }
            if (number instanceof Float) {
                return Float.valueOf(i % number.floatValue());
            }
            if (number instanceof Double) {
                return Double.valueOf(i % number.doubleValue());
            }
            throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
        }
        return Integer.valueOf(i % number.intValue());
    }

    private static Object EW(long j, Number number) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return Long.valueOf(j % number.longValue());
            }
            if (number instanceof Float) {
                return Float.valueOf(((float) j) % number.floatValue());
            }
            if (number instanceof Double) {
                return Double.valueOf(j % number.doubleValue());
            }
            throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
        }
        return Long.valueOf(j % number.intValue());
    }

    private static Object EW(float f, Number number) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return Float.valueOf(f % ((float) number.longValue()));
            }
            if (number instanceof Float) {
                return Float.valueOf(f % number.floatValue());
            }
            if (number instanceof Double) {
                return Double.valueOf(f % number.doubleValue());
            }
            throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
        }
        return Float.valueOf(f % number.intValue());
    }

    private static Object EW(double d, Number number) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return Double.valueOf(d % number.longValue());
            }
            if (number instanceof Float) {
                return Double.valueOf(d % number.floatValue());
            }
            if (number instanceof Double) {
                return Double.valueOf(d % number.doubleValue());
            }
            throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
        }
        return Double.valueOf(d % number.intValue());
    }

    public static Object EW(Number number, Number number2) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return EW(number.longValue(), number2);
            }
            if (number instanceof Float) {
                return EW(number.floatValue(), number2);
            }
            if (number instanceof Double) {
                return EW(number.doubleValue(), number2);
            }
            throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
        }
        return EW(number.intValue(), number2);
    }
}
