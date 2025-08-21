package com.google.ads.interactivemedia.v3.internal;

import java.util.Comparator;
/* loaded from: classes2.dex */
public final class ahg {
    private int a = 0;

    public final ahg a(Object obj, Object obj2) {
        return a(obj, obj2, null);
    }

    private final ahg a(Object obj, Object obj2, Comparator<?> comparator) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (this.a == 0 && obj != obj2) {
            if (obj == null) {
                this.a = -1;
                return this;
            } else if (obj2 == null) {
                this.a = 1;
                return this;
            } else {
                if (obj.getClass().isArray()) {
                    int i9 = 0;
                    if (obj instanceof long[]) {
                        long[] jArr = (long[]) obj;
                        long[] jArr2 = (long[]) obj2;
                        if (this.a == 0 && jArr != jArr2) {
                            if (jArr.length != jArr2.length) {
                                this.a = jArr.length >= jArr2.length ? 1 : -1;
                            } else {
                                while (i9 < jArr.length && (i8 = this.a) == 0) {
                                    long j = jArr[i9];
                                    long j2 = jArr2[i9];
                                    if (i8 == 0) {
                                        this.a = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                                    }
                                    i9++;
                                }
                            }
                        }
                    } else if (obj instanceof int[]) {
                        int[] iArr = (int[]) obj;
                        int[] iArr2 = (int[]) obj2;
                        if (this.a == 0 && iArr != iArr2) {
                            if (iArr.length != iArr2.length) {
                                this.a = iArr.length >= iArr2.length ? 1 : -1;
                            } else {
                                while (i9 < iArr.length && (i7 = this.a) == 0) {
                                    int i10 = iArr[i9];
                                    int i11 = iArr2[i9];
                                    if (i7 == 0) {
                                        this.a = Integer.compare(i10, i11);
                                    }
                                    i9++;
                                }
                            }
                        }
                    } else if (obj instanceof short[]) {
                        short[] sArr = (short[]) obj;
                        short[] sArr2 = (short[]) obj2;
                        if (this.a == 0 && sArr != sArr2) {
                            if (sArr.length != sArr2.length) {
                                this.a = sArr.length >= sArr2.length ? 1 : -1;
                            } else {
                                while (i9 < sArr.length && (i6 = this.a) == 0) {
                                    short s = sArr[i9];
                                    short s2 = sArr2[i9];
                                    if (i6 == 0) {
                                        this.a = Short.compare(s, s2);
                                    }
                                    i9++;
                                }
                            }
                        }
                    } else if (obj instanceof char[]) {
                        char[] cArr = (char[]) obj;
                        char[] cArr2 = (char[]) obj2;
                        if (this.a == 0 && cArr != cArr2) {
                            if (cArr.length != cArr2.length) {
                                this.a = cArr.length >= cArr2.length ? 1 : -1;
                            } else {
                                while (i9 < cArr.length && (i5 = this.a) == 0) {
                                    char c = cArr[i9];
                                    char c2 = cArr2[i9];
                                    if (i5 == 0) {
                                        this.a = Character.compare(c, c2);
                                    }
                                    i9++;
                                }
                            }
                        }
                    } else if (obj instanceof byte[]) {
                        byte[] bArr = (byte[]) obj;
                        byte[] bArr2 = (byte[]) obj2;
                        if (this.a == 0 && bArr != bArr2) {
                            if (bArr.length != bArr2.length) {
                                this.a = bArr.length >= bArr2.length ? 1 : -1;
                            } else {
                                while (i9 < bArr.length && (i4 = this.a) == 0) {
                                    byte b = bArr[i9];
                                    byte b2 = bArr2[i9];
                                    if (i4 == 0) {
                                        this.a = Byte.compare(b, b2);
                                    }
                                    i9++;
                                }
                            }
                        }
                    } else if (obj instanceof double[]) {
                        double[] dArr = (double[]) obj;
                        double[] dArr2 = (double[]) obj2;
                        if (this.a == 0 && dArr != dArr2) {
                            if (dArr.length != dArr2.length) {
                                this.a = dArr.length >= dArr2.length ? 1 : -1;
                            } else {
                                while (i9 < dArr.length && (i3 = this.a) == 0) {
                                    double d = dArr[i9];
                                    double d2 = dArr2[i9];
                                    if (i3 == 0) {
                                        this.a = Double.compare(d, d2);
                                    }
                                    i9++;
                                }
                            }
                        }
                    } else if (obj instanceof float[]) {
                        float[] fArr = (float[]) obj;
                        float[] fArr2 = (float[]) obj2;
                        if (this.a == 0 && fArr != fArr2) {
                            if (fArr.length != fArr2.length) {
                                this.a = fArr.length >= fArr2.length ? 1 : -1;
                            } else {
                                while (i9 < fArr.length && (i2 = this.a) == 0) {
                                    float f = fArr[i9];
                                    float f2 = fArr2[i9];
                                    if (i2 == 0) {
                                        this.a = Float.compare(f, f2);
                                    }
                                    i9++;
                                }
                            }
                        }
                    } else if (obj instanceof boolean[]) {
                        boolean[] zArr = (boolean[]) obj;
                        boolean[] zArr2 = (boolean[]) obj2;
                        if (this.a == 0 && zArr != zArr2) {
                            if (zArr.length != zArr2.length) {
                                this.a = zArr.length >= zArr2.length ? 1 : -1;
                            } else {
                                while (i9 < zArr.length && (i = this.a) == 0) {
                                    boolean z = zArr[i9];
                                    boolean z2 = zArr2[i9];
                                    if (i == 0 && z != z2) {
                                        if (z) {
                                            this.a = 1;
                                        } else {
                                            this.a = -1;
                                        }
                                    }
                                    i9++;
                                }
                            }
                        }
                    } else {
                        Object[] objArr = (Object[]) obj;
                        Object[] objArr2 = (Object[]) obj2;
                        if (this.a == 0 && objArr != objArr2) {
                            if (objArr.length != objArr2.length) {
                                this.a = objArr.length >= objArr2.length ? 1 : -1;
                            } else {
                                while (i9 < objArr.length && this.a == 0) {
                                    a(objArr[i9], objArr2[i9], comparator);
                                    i9++;
                                }
                            }
                        }
                    }
                } else if (comparator == null) {
                    this.a = ((Comparable) obj).compareTo(obj2);
                } else {
                    this.a = comparator.compare(obj, obj2);
                }
                return this;
            }
        }
        return this;
    }

    public final int a() {
        return this.a;
    }
}
