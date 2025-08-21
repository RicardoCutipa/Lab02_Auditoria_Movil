package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes2.dex */
public final class ahh {
    private static final ThreadLocal<Set<ahn<ahl, ahl>>> a = new ThreadLocal<>();
    private List<Class<?>> e;
    private boolean b = true;
    private boolean c = false;
    private boolean d = false;
    private Class<?> f = null;
    private String[] g = null;

    public ahh() {
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        arrayList.add(String.class);
    }

    private static Set<ahn<ahl, ahl>> a() {
        return a.get();
    }

    private static void b(Object obj, Object obj2) {
        Set<ahn<ahl, ahl>> a2 = a();
        if (a2 != null) {
            a2.remove(a(obj, obj2));
            if (a2.isEmpty()) {
                a.remove();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0020, code lost:
        if (r2.isInstance(r6) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002d, code lost:
        if (r1.isInstance(r7) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002f, code lost:
        r3 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0031, code lost:
        r3 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.ads.interactivemedia.v3.internal.ahh c(java.lang.Object r6, java.lang.Object r7) {
        /*
            r5 = this;
            boolean r0 = r5.b
            if (r0 != 0) goto L5
            return r5
        L5:
            if (r6 != r7) goto L8
            return r5
        L8:
            r0 = 0
            if (r6 == 0) goto L6e
            if (r7 != 0) goto Le
            goto L6e
        Le:
            java.lang.Class r1 = r6.getClass()
            java.lang.Class r2 = r7.getClass()
            boolean r3 = r1.isInstance(r7)
            if (r3 == 0) goto L23
            boolean r3 = r2.isInstance(r6)
            if (r3 != 0) goto L2f
            goto L31
        L23:
            boolean r3 = r2.isInstance(r6)
            if (r3 == 0) goto L6b
            boolean r3 = r1.isInstance(r7)
            if (r3 != 0) goto L31
        L2f:
            r3 = r1
            goto L32
        L31:
            r3 = r2
        L32:
            boolean r4 = r3.isArray()     // Catch: java.lang.IllegalArgumentException -> L68
            if (r4 == 0) goto L3c
            r5.d(r6, r7)     // Catch: java.lang.IllegalArgumentException -> L68
            goto L67
        L3c:
            java.util.List<java.lang.Class<?>> r4 = r5.e     // Catch: java.lang.IllegalArgumentException -> L68
            if (r4 == 0) goto L55
            boolean r1 = r4.contains(r1)     // Catch: java.lang.IllegalArgumentException -> L68
            if (r1 != 0) goto L4e
            java.util.List<java.lang.Class<?>> r1 = r5.e     // Catch: java.lang.IllegalArgumentException -> L68
            boolean r1 = r1.contains(r2)     // Catch: java.lang.IllegalArgumentException -> L68
            if (r1 == 0) goto L55
        L4e:
            boolean r6 = r6.equals(r7)     // Catch: java.lang.IllegalArgumentException -> L68
            r5.b = r6     // Catch: java.lang.IllegalArgumentException -> L68
            goto L67
        L55:
            r5.a(r6, r7, r3)     // Catch: java.lang.IllegalArgumentException -> L68
            java.lang.Class r1 = r3.getSuperclass()     // Catch: java.lang.IllegalArgumentException -> L68
            if (r1 == 0) goto L67
            java.lang.Class<?> r1 = r5.f     // Catch: java.lang.IllegalArgumentException -> L68
            if (r3 == r1) goto L67
            java.lang.Class r3 = r3.getSuperclass()     // Catch: java.lang.IllegalArgumentException -> L68
            goto L55
        L67:
            return r5
        L68:
            r5.b = r0
            return r5
        L6b:
            r5.b = r0
            return r5
        L6e:
            r5.b = r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.ahh.c(java.lang.Object, java.lang.Object):com.google.ads.interactivemedia.v3.internal.ahh");
    }

    private final ahh d(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        if (!this.b) {
            return this;
        }
        if (obj == obj2) {
            return this;
        }
        int i = 0;
        if (obj != null && obj2 != null) {
            Class<?> cls = obj.getClass();
            if (cls.isArray()) {
                if (obj.getClass() != obj2.getClass()) {
                    this.b = false;
                } else if (obj instanceof long[]) {
                    long[] jArr = (long[]) obj;
                    long[] jArr2 = (long[]) obj2;
                    if (this.b && jArr != jArr2) {
                        if (jArr.length != jArr2.length) {
                            this.b = false;
                        } else {
                            while (i < jArr.length && this.b) {
                                a(jArr[i], jArr2[i]);
                                i++;
                            }
                        }
                    }
                } else if (obj instanceof int[]) {
                    int[] iArr = (int[]) obj;
                    int[] iArr2 = (int[]) obj2;
                    if (this.b && iArr != iArr2) {
                        if (iArr.length != iArr2.length) {
                            this.b = false;
                        } else {
                            while (i < iArr.length && this.b) {
                                a(iArr[i], iArr2[i]);
                                i++;
                            }
                        }
                    }
                } else if (obj instanceof short[]) {
                    short[] sArr = (short[]) obj;
                    short[] sArr2 = (short[]) obj2;
                    if (this.b && sArr != sArr2) {
                        if (sArr.length != sArr2.length) {
                            this.b = false;
                        } else {
                            for (int i2 = 0; i2 < sArr.length && (z9 = this.b); i2++) {
                                short s = sArr[i2];
                                short s2 = sArr2[i2];
                                if (z9) {
                                    if (s == s2) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    this.b = z10;
                                }
                            }
                        }
                    }
                } else if (obj instanceof char[]) {
                    char[] cArr = (char[]) obj;
                    char[] cArr2 = (char[]) obj2;
                    if (this.b && cArr != cArr2) {
                        if (cArr.length != cArr2.length) {
                            this.b = false;
                        } else {
                            for (int i3 = 0; i3 < cArr.length && (z7 = this.b); i3++) {
                                char c = cArr[i3];
                                char c2 = cArr2[i3];
                                if (z7) {
                                    if (c == c2) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    this.b = z8;
                                }
                            }
                        }
                    }
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = (byte[]) obj2;
                    if (this.b && bArr != bArr2) {
                        if (bArr.length != bArr2.length) {
                            this.b = false;
                        } else {
                            for (int i4 = 0; i4 < bArr.length && (z5 = this.b); i4++) {
                                byte b = bArr[i4];
                                byte b2 = bArr2[i4];
                                if (z5) {
                                    if (b == b2) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    this.b = z6;
                                }
                            }
                        }
                    }
                } else if (obj instanceof double[]) {
                    double[] dArr = (double[]) obj;
                    double[] dArr2 = (double[]) obj2;
                    if (this.b && dArr != dArr2) {
                        if (dArr.length != dArr2.length) {
                            this.b = false;
                        } else {
                            while (i < dArr.length && (z4 = this.b)) {
                                double d = dArr[i];
                                double d2 = dArr2[i];
                                if (z4) {
                                    a(Double.doubleToLongBits(d), Double.doubleToLongBits(d2));
                                }
                                i++;
                            }
                        }
                    }
                } else if (obj instanceof float[]) {
                    float[] fArr = (float[]) obj;
                    float[] fArr2 = (float[]) obj2;
                    if (this.b && fArr != fArr2) {
                        if (fArr.length != fArr2.length) {
                            this.b = false;
                        } else {
                            while (i < fArr.length && (z3 = this.b)) {
                                float f = fArr[i];
                                float f2 = fArr2[i];
                                if (z3) {
                                    a(Float.floatToIntBits(f), Float.floatToIntBits(f2));
                                }
                                i++;
                            }
                        }
                    }
                } else if (obj instanceof boolean[]) {
                    boolean[] zArr = (boolean[]) obj;
                    boolean[] zArr2 = (boolean[]) obj2;
                    if (this.b && zArr != zArr2) {
                        if (zArr.length != zArr2.length) {
                            this.b = false;
                        } else {
                            for (int i5 = 0; i5 < zArr.length && (z = this.b); i5++) {
                                boolean z11 = zArr[i5];
                                boolean z12 = zArr2[i5];
                                if (z) {
                                    if (z11 == z12) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    this.b = z2;
                                }
                            }
                        }
                    }
                } else {
                    Object[] objArr = (Object[]) obj;
                    Object[] objArr2 = (Object[]) obj2;
                    if (this.b && objArr != objArr2) {
                        if (objArr.length != objArr2.length) {
                            this.b = false;
                        } else {
                            while (i < objArr.length && this.b) {
                                d(objArr[i], objArr2[i]);
                                i++;
                            }
                        }
                    }
                }
            } else if (this.d && !ahf.a(cls)) {
                c(obj, obj2);
            } else {
                this.b = obj.equals(obj2);
            }
            return this;
        }
        this.b = false;
        return this;
    }

    private static ahn<ahl, ahl> a(Object obj, Object obj2) {
        return ahn.a(new ahl(obj), new ahl(obj2));
    }

    public static boolean a(Object obj, Object obj2, String... strArr) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        ahh ahhVar = new ahh();
        ahhVar.g = strArr;
        ahhVar.f = null;
        ahhVar.c = false;
        ahhVar.d = false;
        return ahhVar.c(obj, obj2).b;
    }

    private final void a(Object obj, Object obj2, Class<?> cls) {
        Set<ahn<ahl, ahl>> a2 = a();
        ahn<ahl, ahl> a3 = a(obj, obj2);
        ahn a4 = ahn.a(a3.b(), a3.a());
        if (a2 == null || !(a2.contains(a3) || a2.contains(a4))) {
            try {
                Set<ahn<ahl, ahl>> a5 = a();
                if (a5 == null) {
                    a5 = new HashSet<>();
                    a.set(a5);
                }
                a5.add(a(obj, obj2));
                Field[] declaredFields = cls.getDeclaredFields();
                AccessibleObject.setAccessible(declaredFields, true);
                for (int i = 0; i < declaredFields.length && this.b; i++) {
                    Field field = declaredFields[i];
                    if (!ahe.a(this.g, field.getName()) && !field.getName().contains("$") && ((this.c || !Modifier.isTransient(field.getModifiers())) && !Modifier.isStatic(field.getModifiers()) && !field.isAnnotationPresent(ahi.class))) {
                        try {
                            d(field.get(obj), field.get(obj2));
                        } catch (IllegalAccessException unused) {
                            throw new InternalError("Unexpected IllegalAccessException");
                        }
                    }
                }
                b(obj, obj2);
            } catch (Throwable th) {
                b(obj, obj2);
                throw th;
            }
        }
    }

    private final ahh a(long j, long j2) {
        if (this.b) {
            this.b = j == j2;
            return this;
        }
        return this;
    }

    private final ahh a(int i, int i2) {
        if (this.b) {
            this.b = i == i2;
            return this;
        }
        return this;
    }
}
