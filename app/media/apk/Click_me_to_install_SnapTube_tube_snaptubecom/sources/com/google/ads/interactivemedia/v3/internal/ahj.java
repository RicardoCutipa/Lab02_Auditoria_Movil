package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes2.dex */
public final class ahj {
    private static final ThreadLocal<Set<ahl>> a = new ThreadLocal<>();
    private final int b;
    private int c;

    public ahj() {
        this.b = 37;
        this.c = 17;
    }

    private static Set<ahl> a() {
        return a.get();
    }

    private final ahj b(Object obj) {
        if (obj == null) {
            this.c *= this.b;
        } else if (obj.getClass().isArray()) {
            int i = 0;
            if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                int length = jArr.length;
                while (i < length) {
                    a(jArr[i]);
                    i++;
                }
            } else if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                int length2 = iArr.length;
                while (i < length2) {
                    this.c = (this.c * this.b) + iArr[i];
                    i++;
                }
            } else if (obj instanceof short[]) {
                short[] sArr = (short[]) obj;
                int length3 = sArr.length;
                while (i < length3) {
                    this.c = (this.c * this.b) + sArr[i];
                    i++;
                }
            } else if (obj instanceof char[]) {
                char[] cArr = (char[]) obj;
                int length4 = cArr.length;
                while (i < length4) {
                    this.c = (this.c * this.b) + cArr[i];
                    i++;
                }
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                int length5 = bArr.length;
                while (i < length5) {
                    this.c = (this.c * this.b) + bArr[i];
                    i++;
                }
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                int length6 = dArr.length;
                while (i < length6) {
                    a(Double.doubleToLongBits(dArr[i]));
                    i++;
                }
            } else if (obj instanceof float[]) {
                float[] fArr = (float[]) obj;
                int length7 = fArr.length;
                while (i < length7) {
                    this.c = (this.c * this.b) + Float.floatToIntBits(fArr[i]);
                    i++;
                }
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                int length8 = zArr.length;
                while (i < length8) {
                    this.c = (this.c * this.b) + (!zArr[i] ? 1 : 0);
                    i++;
                }
            } else {
                Object[] objArr = (Object[]) obj;
                int length9 = objArr.length;
                while (i < length9) {
                    b(objArr[i]);
                    i++;
                }
            }
        } else {
            this.c = (this.c * this.b) + obj.hashCode();
        }
        return this;
    }

    public final int hashCode() {
        return this.c;
    }

    private static void a(Object obj, Class<?> cls, ahj ahjVar, boolean z, String[] strArr) {
        Set<ahl> a2 = a();
        if (a2 == null || !a2.contains(new ahl(obj))) {
            try {
                Set<ahl> a3 = a();
                if (a3 == null) {
                    a3 = new HashSet<>();
                    a.set(a3);
                }
                a3.add(new ahl(obj));
                Field[] declaredFields = cls.getDeclaredFields();
                AccessibleObject.setAccessible(declaredFields, true);
                for (Field field : declaredFields) {
                    if (!ahe.a(strArr, field.getName()) && !field.getName().contains("$") && ((z || !Modifier.isTransient(field.getModifiers())) && !Modifier.isStatic(field.getModifiers()) && !field.isAnnotationPresent(ahk.class))) {
                        try {
                            ahjVar.b(field.get(obj));
                        } catch (IllegalAccessException unused) {
                            throw new InternalError("Unexpected IllegalAccessException");
                        }
                    }
                }
                a(obj);
            } catch (Throwable th) {
                a(obj);
                throw th;
            }
        }
    }

    private ahj(int i, int i2) {
        this.c = 0;
        qi.a(i % 2 != 0, "HashCodeBuilder requires an odd initial value", new Object[0]);
        qi.a(i2 % 2 != 0, "HashCodeBuilder requires an odd multiplier", new Object[0]);
        this.b = i2;
        this.c = i;
    }

    private static <T> int a(int i, int i2, T t, boolean z, Class<? super T> cls, String... strArr) {
        qi.a(t != null, "The object to build a hash code for must not be null", new Object[0]);
        ahj ahjVar = new ahj(17, 37);
        Class<?> cls2 = t.getClass();
        a(t, cls2, ahjVar, false, strArr);
        while (cls2.getSuperclass() != null) {
            cls2 = cls2.getSuperclass();
            a(t, cls2, ahjVar, false, strArr);
        }
        return ahjVar.c;
    }

    public static int a(Object obj, String... strArr) {
        return a(17, 37, obj, false, null, strArr);
    }

    private static void a(Object obj) {
        Set<ahl> a2 = a();
        if (a2 != null) {
            a2.remove(new ahl(obj));
            if (a2.isEmpty()) {
                a.remove();
            }
        }
    }

    private final ahj a(long j) {
        this.c = (this.c * this.b) + ((int) (j ^ (j >> 32)));
        return this;
    }
}
