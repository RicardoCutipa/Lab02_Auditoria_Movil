package n1;

import java.util.Arrays;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class o5 {

    /* renamed from: f  reason: collision with root package name */
    public static final o5 f2981f = new o5(0, new int[0], new Object[0], false);

    /* renamed from: a  reason: collision with root package name */
    public int f2982a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f2983b;

    /* renamed from: c  reason: collision with root package name */
    public Object[] f2984c;

    /* renamed from: d  reason: collision with root package name */
    public int f2985d;
    public boolean e;

    public o5() {
        this(0, new int[8], new Object[8], true);
    }

    public final void a(int i6, Object obj) {
        int i7;
        if (this.e) {
            int i8 = this.f2982a;
            int[] iArr = this.f2983b;
            if (i8 == iArr.length) {
                if (i8 < 4) {
                    i7 = 8;
                } else {
                    i7 = i8 >> 1;
                }
                int i9 = i8 + i7;
                this.f2983b = Arrays.copyOf(iArr, i9);
                this.f2984c = Arrays.copyOf(this.f2984c, i9);
            }
            int[] iArr2 = this.f2983b;
            int i10 = this.f2982a;
            iArr2[i10] = i6;
            this.f2984c[i10] = obj;
            this.f2982a = i10 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void b(t2 t2Var) {
        if (this.f2982a == 0) {
            return;
        }
        t2Var.getClass();
        for (int i6 = 0; i6 < this.f2982a; i6++) {
            int i7 = this.f2983b[i6];
            Object obj = this.f2984c[i6];
            int i8 = i7 >>> 3;
            int i9 = i7 & 7;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 == 5) {
                                t2Var.n(i8, ((Integer) obj).intValue());
                            } else {
                                int i10 = p3.f2996a;
                                throw new RuntimeException(new s3());
                            }
                        } else {
                            t2Var.f3069a.A(i8, 3);
                            ((o5) obj).b(t2Var);
                            t2Var.f3069a.A(i8, 4);
                        }
                    } else {
                        t2Var.f(i8, (o2) obj);
                    }
                } else {
                    t2Var.o(i8, ((Long) obj).longValue());
                }
            } else {
                t2Var.d(i8, ((Long) obj).longValue());
            }
        }
    }

    public final int c() {
        int Y;
        int i6 = this.f2985d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f2982a; i8++) {
            int i9 = this.f2983b[i8];
            int i10 = i9 >>> 3;
            int i11 = i9 & 7;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 5) {
                                ((Integer) this.f2984c[i8]).intValue();
                                Y = s2.j0(i10);
                            } else {
                                int i12 = p3.f2996a;
                                throw new IllegalStateException(new s3());
                            }
                        } else {
                            i7 = ((o5) this.f2984c[i8]).c() + (s2.X(i10) << 1) + i7;
                        }
                    } else {
                        Y = s2.Q(i10, (o2) this.f2984c[i8]);
                    }
                } else {
                    ((Long) this.f2984c[i8]).longValue();
                    Y = s2.e0(i10);
                }
            } else {
                Y = s2.Y(i10, ((Long) this.f2984c[i8]).longValue());
            }
            i7 = Y + i7;
        }
        this.f2985d = i7;
        return i7;
    }

    public final boolean equals(Object obj) {
        boolean z5;
        boolean z6;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof o5)) {
            return false;
        }
        o5 o5Var = (o5) obj;
        int i6 = this.f2982a;
        if (i6 == o5Var.f2982a) {
            int[] iArr = this.f2983b;
            int[] iArr2 = o5Var.f2983b;
            int i7 = 0;
            while (true) {
                if (i7 < i6) {
                    if (iArr[i7] != iArr2[i7]) {
                        z5 = false;
                        break;
                    }
                    i7++;
                } else {
                    z5 = true;
                    break;
                }
            }
            if (z5) {
                Object[] objArr = this.f2984c;
                Object[] objArr2 = o5Var.f2984c;
                int i8 = this.f2982a;
                int i9 = 0;
                while (true) {
                    if (i9 < i8) {
                        if (!objArr[i9].equals(objArr2[i9])) {
                            z6 = false;
                            break;
                        }
                        i9++;
                    } else {
                        z6 = true;
                        break;
                    }
                }
                if (z6) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6 = this.f2982a;
        int i7 = (i6 + 527) * 31;
        int[] iArr = this.f2983b;
        int i8 = 17;
        int i9 = 17;
        for (int i10 = 0; i10 < i6; i10++) {
            i9 = (i9 * 31) + iArr[i10];
        }
        int i11 = (i7 + i9) * 31;
        Object[] objArr = this.f2984c;
        int i12 = this.f2982a;
        for (int i13 = 0; i13 < i12; i13++) {
            i8 = (i8 * 31) + objArr[i13].hashCode();
        }
        return i11 + i8;
    }

    public o5(int i6, int[] iArr, Object[] objArr, boolean z5) {
        this.f2985d = -1;
        this.f2982a = i6;
        this.f2983b = iArr;
        this.f2984c = objArr;
        this.e = z5;
    }
}
