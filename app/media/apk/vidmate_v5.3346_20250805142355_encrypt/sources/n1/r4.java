package n1;

import com.bytedance.boost_multidex.Constants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.proto.CodedOutputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class r4<T> implements e5<T> {

    /* renamed from: p  reason: collision with root package name */
    public static final int[] f3032p = new int[0];

    /* renamed from: q  reason: collision with root package name */
    public static final Unsafe f3033q = v5.l();

    /* renamed from: a  reason: collision with root package name */
    public final int[] f3034a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f3035b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3036c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3037d;
    public final n4 e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f3038f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f3039g;

    /* renamed from: h  reason: collision with root package name */
    public final int[] f3040h;

    /* renamed from: i  reason: collision with root package name */
    public final int f3041i;

    /* renamed from: j  reason: collision with root package name */
    public final int f3042j;

    /* renamed from: k  reason: collision with root package name */
    public final u4 f3043k;

    /* renamed from: l  reason: collision with root package name */
    public final y3 f3044l;

    /* renamed from: m  reason: collision with root package name */
    public final p5<?, ?> f3045m;

    /* renamed from: n  reason: collision with root package name */
    public final x2<?> f3046n;

    /* renamed from: o  reason: collision with root package name */
    public final k4 f3047o;

    public r4(int[] iArr, Object[] objArr, int i6, int i7, n4 n4Var, boolean z5, int[] iArr2, int i8, int i9, u4 u4Var, y3 y3Var, p5 p5Var, x2 x2Var, k4 k4Var) {
        this.f3034a = iArr;
        this.f3035b = objArr;
        this.f3036c = i6;
        this.f3037d = i7;
        boolean z6 = n4Var instanceof i3;
        this.f3039g = z5;
        this.f3038f = x2Var != null && x2Var.e(n4Var);
        this.f3040h = iArr2;
        this.f3041i = i8;
        this.f3042j = i9;
        this.f3043k = u4Var;
        this.f3044l = y3Var;
        this.f3045m = p5Var;
        this.f3046n = x2Var;
        this.e = n4Var;
        this.f3047o = k4Var;
    }

    public static <T> int F(T t6, long j6) {
        return ((Integer) v5.t(t6, j6)).intValue();
    }

    public static <T> long G(T t6, long j6) {
        return ((Long) v5.t(t6, j6)).longValue();
    }

    public static o5 H(Object obj) {
        i3 i3Var = (i3) obj;
        o5 o5Var = i3Var.zzb;
        if (o5Var == o5.f2981f) {
            o5 o5Var2 = new o5();
            i3Var.zzb = o5Var2;
            return o5Var2;
        }
        return o5Var;
    }

    public static Field m(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(k3.e.c(arrays, name.length() + k3.e.c(str, 40)));
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            throw new RuntimeException(k3.e.f(sb, " not found. Known fields are ", arrays));
        }
    }

    public static List<?> n(Object obj, long j6) {
        return (List) v5.t(obj, j6);
    }

    public static r4 o(l4 l4Var, u4 u4Var, y3 y3Var, p5 p5Var, x2 x2Var, k4 k4Var) {
        boolean z5;
        int i6;
        int charAt;
        int charAt2;
        int charAt3;
        int charAt4;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        char charAt5;
        int i10;
        char charAt6;
        int i11;
        char charAt7;
        int i12;
        char charAt8;
        int i13;
        char charAt9;
        int i14;
        char charAt10;
        int i15;
        char charAt11;
        int i16;
        char charAt12;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int objectFieldOffset;
        boolean z6;
        Object[] objArr;
        int i23;
        int i24;
        int i25;
        int i26;
        Field m6;
        char charAt13;
        int i27;
        int i28;
        int i29;
        int i30;
        Field m7;
        Field m8;
        int i31;
        char charAt14;
        int i32;
        char charAt15;
        int i33;
        char charAt16;
        int i34;
        char charAt17;
        if (l4Var instanceof d5) {
            d5 d5Var = (d5) l4Var;
            int i35 = 0;
            if (d5Var.a() == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            String d2 = d5Var.d();
            int length = d2.length();
            if (d2.charAt(0) >= 55296) {
                int i36 = 1;
                while (true) {
                    i6 = i36 + 1;
                    if (d2.charAt(i36) < 55296) {
                        break;
                    }
                    i36 = i6;
                }
            } else {
                i6 = 1;
            }
            int i37 = i6 + 1;
            int charAt18 = d2.charAt(i6);
            if (charAt18 >= 55296) {
                int i38 = charAt18 & 8191;
                int i39 = 13;
                while (true) {
                    i34 = i37 + 1;
                    charAt17 = d2.charAt(i37);
                    if (charAt17 < 55296) {
                        break;
                    }
                    i38 |= (charAt17 & 8191) << i39;
                    i39 += 13;
                    i37 = i34;
                }
                charAt18 = i38 | (charAt17 << i39);
                i37 = i34;
            }
            if (charAt18 == 0) {
                iArr = f3032p;
                i8 = 0;
                charAt = 0;
                charAt2 = 0;
                charAt3 = 0;
                i7 = 0;
                charAt4 = 0;
            } else {
                int i40 = i37 + 1;
                int charAt19 = d2.charAt(i37);
                if (charAt19 >= 55296) {
                    int i41 = charAt19 & 8191;
                    int i42 = 13;
                    while (true) {
                        i16 = i40 + 1;
                        charAt12 = d2.charAt(i40);
                        if (charAt12 < 55296) {
                            break;
                        }
                        i41 |= (charAt12 & 8191) << i42;
                        i42 += 13;
                        i40 = i16;
                    }
                    charAt19 = i41 | (charAt12 << i42);
                    i40 = i16;
                }
                int i43 = i40 + 1;
                int charAt20 = d2.charAt(i40);
                if (charAt20 >= 55296) {
                    int i44 = charAt20 & 8191;
                    int i45 = 13;
                    while (true) {
                        i15 = i43 + 1;
                        charAt11 = d2.charAt(i43);
                        if (charAt11 < 55296) {
                            break;
                        }
                        i44 |= (charAt11 & 8191) << i45;
                        i45 += 13;
                        i43 = i15;
                    }
                    charAt20 = i44 | (charAt11 << i45);
                    i43 = i15;
                }
                int i46 = i43 + 1;
                charAt = d2.charAt(i43);
                if (charAt >= 55296) {
                    int i47 = charAt & 8191;
                    int i48 = 13;
                    while (true) {
                        i14 = i46 + 1;
                        charAt10 = d2.charAt(i46);
                        if (charAt10 < 55296) {
                            break;
                        }
                        i47 |= (charAt10 & 8191) << i48;
                        i48 += 13;
                        i46 = i14;
                    }
                    charAt = i47 | (charAt10 << i48);
                    i46 = i14;
                }
                int i49 = i46 + 1;
                charAt2 = d2.charAt(i46);
                if (charAt2 >= 55296) {
                    int i50 = charAt2 & 8191;
                    int i51 = 13;
                    while (true) {
                        i13 = i49 + 1;
                        charAt9 = d2.charAt(i49);
                        if (charAt9 < 55296) {
                            break;
                        }
                        i50 |= (charAt9 & 8191) << i51;
                        i51 += 13;
                        i49 = i13;
                    }
                    charAt2 = i50 | (charAt9 << i51);
                    i49 = i13;
                }
                int i52 = i49 + 1;
                charAt3 = d2.charAt(i49);
                if (charAt3 >= 55296) {
                    int i53 = charAt3 & 8191;
                    int i54 = 13;
                    while (true) {
                        i12 = i52 + 1;
                        charAt8 = d2.charAt(i52);
                        if (charAt8 < 55296) {
                            break;
                        }
                        i53 |= (charAt8 & 8191) << i54;
                        i54 += 13;
                        i52 = i12;
                    }
                    charAt3 = i53 | (charAt8 << i54);
                    i52 = i12;
                }
                int i55 = i52 + 1;
                int charAt21 = d2.charAt(i52);
                if (charAt21 >= 55296) {
                    int i56 = charAt21 & 8191;
                    int i57 = 13;
                    while (true) {
                        i11 = i55 + 1;
                        charAt7 = d2.charAt(i55);
                        if (charAt7 < 55296) {
                            break;
                        }
                        i56 |= (charAt7 & 8191) << i57;
                        i57 += 13;
                        i55 = i11;
                    }
                    charAt21 = i56 | (charAt7 << i57);
                    i55 = i11;
                }
                int i58 = i55 + 1;
                int charAt22 = d2.charAt(i55);
                if (charAt22 >= 55296) {
                    int i59 = charAt22 & 8191;
                    int i60 = 13;
                    while (true) {
                        i10 = i58 + 1;
                        charAt6 = d2.charAt(i58);
                        if (charAt6 < 55296) {
                            break;
                        }
                        i59 |= (charAt6 & 8191) << i60;
                        i60 += 13;
                        i58 = i10;
                    }
                    charAt22 = i59 | (charAt6 << i60);
                    i58 = i10;
                }
                int i61 = i58 + 1;
                charAt4 = d2.charAt(i58);
                if (charAt4 >= 55296) {
                    int i62 = charAt4 & 8191;
                    int i63 = i61;
                    int i64 = 13;
                    while (true) {
                        i9 = i63 + 1;
                        charAt5 = d2.charAt(i63);
                        if (charAt5 < 55296) {
                            break;
                        }
                        i62 |= (charAt5 & 8191) << i64;
                        i64 += 13;
                        i63 = i9;
                    }
                    charAt4 = i62 | (charAt5 << i64);
                    i61 = i9;
                }
                i7 = (charAt19 << 1) + charAt20;
                i8 = charAt21;
                iArr = new int[charAt4 + charAt21 + charAt22];
                i35 = charAt19;
                i37 = i61;
            }
            Unsafe unsafe = f3033q;
            Object[] e = d5Var.e();
            Class<?> cls = d5Var.c().getClass();
            int i65 = i37;
            int[] iArr2 = new int[charAt3 * 3];
            Object[] objArr2 = new Object[charAt3 << 1];
            int i66 = charAt4 + i8;
            int i67 = charAt4;
            int i68 = i65;
            int i69 = i66;
            int i70 = 0;
            int i71 = 0;
            while (i68 < length) {
                int i72 = i68 + 1;
                int charAt23 = d2.charAt(i68);
                if (charAt23 >= 55296) {
                    int i73 = charAt23 & 8191;
                    int i74 = i72;
                    int i75 = 13;
                    while (true) {
                        i33 = i74 + 1;
                        charAt16 = d2.charAt(i74);
                        i17 = length;
                        if (charAt16 < 55296) {
                            break;
                        }
                        i73 |= (charAt16 & 8191) << i75;
                        i75 += 13;
                        i74 = i33;
                        length = i17;
                    }
                    charAt23 = i73 | (charAt16 << i75);
                    i18 = i33;
                } else {
                    i17 = length;
                    i18 = i72;
                }
                int i76 = i18 + 1;
                int charAt24 = d2.charAt(i18);
                if (charAt24 >= 55296) {
                    int i77 = charAt24 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i32 = i78 + 1;
                        charAt15 = d2.charAt(i78);
                        i19 = charAt4;
                        if (charAt15 < 55296) {
                            break;
                        }
                        i77 |= (charAt15 & 8191) << i79;
                        i79 += 13;
                        i78 = i32;
                        charAt4 = i19;
                    }
                    charAt24 = i77 | (charAt15 << i79);
                    i20 = i32;
                } else {
                    i19 = charAt4;
                    i20 = i76;
                }
                int i80 = charAt24 & 255;
                int i81 = charAt2;
                if ((charAt24 & 1024) != 0) {
                    iArr[i70] = i71;
                    i70++;
                }
                if (i80 >= 51) {
                    int i82 = i20 + 1;
                    int charAt25 = d2.charAt(i20);
                    if (charAt25 >= 55296) {
                        int i83 = charAt25 & 8191;
                        int i84 = i82;
                        int i85 = 13;
                        while (true) {
                            i31 = i84 + 1;
                            charAt14 = d2.charAt(i84);
                            i21 = charAt;
                            if (charAt14 < 55296) {
                                break;
                            }
                            i83 |= (charAt14 & 8191) << i85;
                            i85 += 13;
                            i84 = i31;
                            charAt = i21;
                        }
                        charAt25 = i83 | (charAt14 << i85);
                        i29 = i31;
                    } else {
                        i21 = charAt;
                        i29 = i82;
                    }
                    int i86 = i80 - 51;
                    i26 = i29;
                    if (i86 != 9 && i86 != 17) {
                        if (i86 == 12 && !z5) {
                            objArr2[((i71 / 3) << 1) + 1] = e[i7];
                            i7++;
                        }
                        i30 = 1;
                    } else {
                        i30 = 1;
                        objArr2[((i71 / 3) << 1) + 1] = e[i7];
                        i7++;
                    }
                    int i87 = charAt25 << i30;
                    Object obj = e[i87];
                    if (obj instanceof Field) {
                        m7 = (Field) obj;
                    } else {
                        m7 = m(cls, (String) obj);
                        e[i87] = m7;
                    }
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(m7);
                    int i88 = i87 + 1;
                    Object obj2 = e[i88];
                    if (obj2 instanceof Field) {
                        m8 = (Field) obj2;
                    } else {
                        m8 = m(cls, (String) obj2);
                        e[i88] = m8;
                    }
                    i23 = (int) unsafe.objectFieldOffset(m8);
                    objArr = objArr2;
                    objectFieldOffset = objectFieldOffset2;
                    i25 = 0;
                    i22 = i7;
                    z6 = z5;
                } else {
                    i21 = charAt;
                    int i89 = i7 + 1;
                    Field m9 = m(cls, (String) e[i7]);
                    if (i80 != 9 && i80 != 17) {
                        if (i80 != 27 && i80 != 49) {
                            if (i80 != 12 && i80 != 30 && i80 != 44) {
                                if (i80 == 50) {
                                    int i90 = i67 + 1;
                                    iArr[i67] = i71;
                                    int i91 = (i71 / 3) << 1;
                                    i22 = i89 + 1;
                                    objArr2[i91] = e[i89];
                                    if ((charAt24 & 2048) != 0) {
                                        i89 = i22 + 1;
                                        objArr2[i91 + 1] = e[i22];
                                        i67 = i90;
                                    } else {
                                        i67 = i90;
                                    }
                                }
                            } else if (!z5) {
                                i22 = i89 + 1;
                                objArr2[((i71 / 3) << 1) + 1] = e[i89];
                            }
                        } else {
                            i22 = i89 + 1;
                            objArr2[((i71 / 3) << 1) + 1] = e[i89];
                        }
                        objectFieldOffset = (int) unsafe.objectFieldOffset(m9);
                        if ((charAt24 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 4096 && i80 <= 17) {
                            int i92 = i20 + 1;
                            int charAt26 = d2.charAt(i20);
                            if (charAt26 >= 55296) {
                                int i93 = charAt26 & 8191;
                                int i94 = 13;
                                while (true) {
                                    i24 = i92 + 1;
                                    charAt13 = d2.charAt(i92);
                                    if (charAt13 < 55296) {
                                        break;
                                    }
                                    i93 |= (charAt13 & 8191) << i94;
                                    i94 += 13;
                                    i92 = i24;
                                }
                                charAt26 = i93 | (charAt13 << i94);
                            } else {
                                i24 = i92;
                            }
                            int i95 = (charAt26 / 32) + (i35 << 1);
                            Object obj3 = e[i95];
                            if (obj3 instanceof Field) {
                                m6 = (Field) obj3;
                            } else {
                                m6 = m(cls, (String) obj3);
                                e[i95] = m6;
                            }
                            z6 = z5;
                            objArr = objArr2;
                            i23 = (int) unsafe.objectFieldOffset(m6);
                            i25 = charAt26 % 32;
                        } else {
                            z6 = z5;
                            objArr = objArr2;
                            i23 = 1048575;
                            i24 = i20;
                            i25 = 0;
                        }
                        if (i80 >= 18 && i80 <= 49) {
                            iArr[i69] = objectFieldOffset;
                            i69++;
                        }
                        i26 = i24;
                    } else {
                        objArr2[((i71 / 3) << 1) + 1] = m9.getType();
                    }
                    i22 = i89;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(m9);
                    if ((charAt24 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 4096) {
                    }
                    z6 = z5;
                    objArr = objArr2;
                    i23 = 1048575;
                    i24 = i20;
                    i25 = 0;
                    if (i80 >= 18) {
                        iArr[i69] = objectFieldOffset;
                        i69++;
                    }
                    i26 = i24;
                }
                int i96 = i71 + 1;
                iArr2[i71] = charAt23;
                int i97 = i96 + 1;
                if ((charAt24 & 512) != 0) {
                    i27 = 536870912;
                } else {
                    i27 = 0;
                }
                if ((charAt24 & 256) != 0) {
                    i28 = 268435456;
                } else {
                    i28 = 0;
                }
                iArr2[i96] = i28 | i27 | (i80 << 20) | objectFieldOffset;
                i71 = i97 + 1;
                iArr2[i97] = (i25 << 20) | i23;
                z5 = z6;
                charAt2 = i81;
                objArr2 = objArr;
                i68 = i26;
                length = i17;
                charAt4 = i19;
                i7 = i22;
                charAt = i21;
            }
            return new r4(iArr2, objArr2, charAt, charAt2, d5Var.c(), z5, iArr, charAt4, i66, u4Var, y3Var, p5Var, x2Var, k4Var);
        }
        ((m5) l4Var).a();
        throw null;
    }

    public static void r(int i6, Object obj, t2 t2Var) {
        if (obj instanceof String) {
            t2Var.f3069a.C(i6, (String) obj);
            return;
        }
        t2Var.f(i6, (o2) obj);
    }

    public final void A(T t6, int i6, int i7) {
        v5.h(i6, this.f3034a[i7 + 2] & 1048575, t6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B(java.lang.Object r18, n1.t2 r19) {
        /*
            Method dump skipped, instructions count: 1364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.r4.B(java.lang.Object, n1.t2):void");
    }

    public final m3 C(int i6) {
        return (m3) this.f3035b[((i6 / 3) << 1) + 1];
    }

    public final boolean D(int i6, Object obj, Object obj2) {
        if (u(i6, obj) == u(i6, obj2)) {
            return true;
        }
        return false;
    }

    public final int E(int i6) {
        return this.f3034a[i6 + 1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c1, code lost:
        if (java.lang.Double.doubleToLongBits(n1.v5.s(r10, r6)) == java.lang.Double.doubleToLongBits(n1.v5.s(r11, r6))) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
        if (n1.g5.l(n1.v5.t(r10, r6), n1.v5.t(r11, r6)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006c, code lost:
        if (n1.g5.l(n1.v5.t(r10, r6), n1.v5.t(r11, r6)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
        if (n1.v5.k(r10, r6) == n1.v5.k(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0092, code lost:
        if (n1.v5.b(r10, r6) == n1.v5.b(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
        if (n1.v5.k(r10, r6) == n1.v5.k(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b8, code lost:
        if (n1.v5.b(r10, r6) == n1.v5.b(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
        if (n1.v5.b(r10, r6) == n1.v5.b(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00dc, code lost:
        if (n1.v5.b(r10, r6) == n1.v5.b(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f2, code lost:
        if (n1.g5.l(n1.v5.t(r10, r6), n1.v5.t(r11, r6)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0108, code lost:
        if (n1.g5.l(n1.v5.t(r10, r6), n1.v5.t(r11, r6)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x011e, code lost:
        if (n1.g5.l(n1.v5.t(r10, r6), n1.v5.t(r11, r6)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0130, code lost:
        if (n1.v5.o(r10, r6) == n1.v5.o(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0142, code lost:
        if (n1.v5.b(r10, r6) == n1.v5.b(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0156, code lost:
        if (n1.v5.k(r10, r6) == n1.v5.k(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0167, code lost:
        if (n1.v5.b(r10, r6) == n1.v5.b(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x017a, code lost:
        if (n1.v5.k(r10, r6) == n1.v5.k(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x018d, code lost:
        if (n1.v5.k(r10, r6) == n1.v5.k(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01a6, code lost:
        if (java.lang.Float.floatToIntBits(n1.v5.p(r10, r6)) == java.lang.Float.floatToIntBits(n1.v5.p(r11, r6))) goto L85;
     */
    @Override // n1.e5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(T r10, T r11) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.r4.a(java.lang.Object, java.lang.Object):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0302, code lost:
        if (r0 == r8) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x034b, code lost:
        if (r0 == r15) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0366, code lost:
        r2 = r16;
        r9 = r21;
        r10 = r24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v22, types: [int] */
    @Override // n1.e5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(T r30, byte[] r31, int r32, int r33, n1.k2 r34) {
        /*
            Method dump skipped, instructions count: 982
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.r4.b(java.lang.Object, byte[], int, int, n1.k2):void");
    }

    @Override // n1.e5
    public final T c() {
        return (T) this.f3043k.a(this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x051d  */
    @Override // n1.e5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(java.lang.Object r13, n1.t2 r14) {
        /*
            Method dump skipped, instructions count: 1486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.r4.d(java.lang.Object, n1.t2):void");
    }

    @Override // n1.e5
    public final void e(T t6, T t7) {
        t7.getClass();
        for (int i6 = 0; i6 < this.f3034a.length; i6 += 3) {
            int E = E(i6);
            long j6 = 1048575 & E;
            int i7 = this.f3034a[i6];
            switch ((E & 267386880) >>> 20) {
                case 0:
                    if (u(i6, t7)) {
                        v5.d(t6, j6, v5.s(t7, j6));
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (u(i6, t7)) {
                        v5.e(t6, j6, v5.p(t7, j6));
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (u(i6, t7)) {
                        v5.f3108d.e(t6, j6, v5.k(t7, j6));
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (u(i6, t7)) {
                        v5.f3108d.e(t6, j6, v5.k(t7, j6));
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (u(i6, t7)) {
                        v5.h(v5.b(t7, j6), j6, t6);
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (u(i6, t7)) {
                        v5.f3108d.e(t6, j6, v5.k(t7, j6));
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (u(i6, t7)) {
                        v5.h(v5.b(t7, j6), j6, t6);
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (u(i6, t7)) {
                        v5.f(t6, j6, v5.o(t7, j6));
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (u(i6, t7)) {
                        v5.i(j6, t6, v5.t(t7, j6));
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    q(i6, t6, t7);
                    break;
                case 10:
                    if (u(i6, t7)) {
                        v5.i(j6, t6, v5.t(t7, j6));
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (u(i6, t7)) {
                        v5.h(v5.b(t7, j6), j6, t6);
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (u(i6, t7)) {
                        v5.h(v5.b(t7, j6), j6, t6);
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case ModuleDescriptor.MODULE_VERSION /* 13 */:
                    if (u(i6, t7)) {
                        v5.h(v5.b(t7, j6), j6, t6);
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case Constants.MIN_SDK_VERSION /* 14 */:
                    if (u(i6, t7)) {
                        v5.f3108d.e(t6, j6, v5.k(t7, j6));
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (u(i6, t7)) {
                        v5.h(v5.b(t7, j6), j6, t6);
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case CommonUtils.DEVICE_STATE_VENDORINTERNAL /* 16 */:
                    if (u(i6, t7)) {
                        v5.f3108d.e(t6, j6, v5.k(t7, j6));
                        y(i6, t6);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    q(i6, t6, t7);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case Constants.ENDHDR /* 22 */:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case CommonUtils.DEVICE_STATE_COMPROMISEDLIBRARIES /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f3044l.a(j6, t6, t7);
                    break;
                case 50:
                    k4 k4Var = this.f3047o;
                    Class<?> cls = g5.f2836a;
                    v5.i(j6, t6, k4Var.a(v5.t(t6, j6), v5.t(t7, j6)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (v(t7, i7, i6)) {
                        v5.i(j6, t6, v5.t(t7, j6));
                        A(t6, i7, i6);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    z(i6, t6, t7);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (v(t7, i7, i6)) {
                        v5.i(j6, t6, v5.t(t7, j6));
                        A(t6, i7, i6);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    z(i6, t6, t7);
                    break;
            }
        }
        p5<?, ?> p5Var = this.f3045m;
        Class<?> cls2 = g5.f2836a;
        p5Var.c(t6, p5Var.g(p5Var.e(t6), p5Var.e(t7)));
        if (this.f3038f) {
            g5.k(this.f3046n, t6, t7);
        }
    }

    public final int f(T t6, byte[] bArr, int i6, int i7, int i8, int i9, int i10, int i11, int i12, long j6, int i13, k2 k2Var) {
        int k6;
        Unsafe unsafe = f3033q;
        long j7 = this.f3034a[i13 + 2] & 1048575;
        switch (i12) {
            case 51:
                if (i10 == 1) {
                    unsafe.putObject(t6, j6, Double.valueOf(l2.m(bArr, i6)));
                    k6 = i6 + 8;
                    unsafe.putInt(t6, j7, i9);
                    return k6;
                }
                return i6;
            case 52:
                if (i10 == 5) {
                    unsafe.putObject(t6, j6, Float.valueOf(l2.o(bArr, i6)));
                    k6 = i6 + 4;
                    unsafe.putInt(t6, j7, i9);
                    return k6;
                }
                return i6;
            case 53:
            case 54:
                if (i10 == 0) {
                    k6 = l2.k(bArr, i6, k2Var);
                    unsafe.putObject(t6, j6, Long.valueOf(k2Var.f2913b));
                    unsafe.putInt(t6, j7, i9);
                    return k6;
                }
                return i6;
            case 55:
            case 62:
                if (i10 == 0) {
                    k6 = l2.i(bArr, i6, k2Var);
                    unsafe.putObject(t6, j6, Integer.valueOf(k2Var.f2912a));
                    unsafe.putInt(t6, j7, i9);
                    return k6;
                }
                return i6;
            case 56:
            case 65:
                if (i10 == 1) {
                    unsafe.putObject(t6, j6, Long.valueOf(l2.l(bArr, i6)));
                    k6 = i6 + 8;
                    unsafe.putInt(t6, j7, i9);
                    return k6;
                }
                return i6;
            case 57:
            case 64:
                if (i10 == 5) {
                    unsafe.putObject(t6, j6, Integer.valueOf(l2.h(bArr, i6)));
                    k6 = i6 + 4;
                    unsafe.putInt(t6, j7, i9);
                    return k6;
                }
                return i6;
            case 58:
                if (i10 == 0) {
                    k6 = l2.k(bArr, i6, k2Var);
                    unsafe.putObject(t6, j6, Boolean.valueOf(k2Var.f2913b != 0));
                    unsafe.putInt(t6, j7, i9);
                    return k6;
                }
                return i6;
            case 59:
                if (i10 == 2) {
                    int i14 = l2.i(bArr, i6, k2Var);
                    int i15 = k2Var.f2912a;
                    if (i15 == 0) {
                        unsafe.putObject(t6, j6, "");
                    } else if ((i11 & 536870912) != 0 && !w5.b(bArr, i14, i14 + i15)) {
                        throw p3.d();
                    } else {
                        unsafe.putObject(t6, j6, new String(bArr, i14, i15, l3.f2928a));
                        i14 += i15;
                    }
                    unsafe.putInt(t6, j7, i9);
                    return i14;
                }
                return i6;
            case 60:
                if (i10 == 2) {
                    int g6 = l2.g(p(i13), bArr, i6, i7, k2Var);
                    Object object = unsafe.getInt(t6, j7) == i9 ? unsafe.getObject(t6, j6) : null;
                    if (object == null) {
                        unsafe.putObject(t6, j6, k2Var.f2914c);
                    } else {
                        unsafe.putObject(t6, j6, l3.b(object, k2Var.f2914c));
                    }
                    unsafe.putInt(t6, j7, i9);
                    return g6;
                }
                return i6;
            case 61:
                if (i10 == 2) {
                    k6 = l2.q(bArr, i6, k2Var);
                    unsafe.putObject(t6, j6, k2Var.f2914c);
                    unsafe.putInt(t6, j7, i9);
                    return k6;
                }
                return i6;
            case 63:
                if (i10 == 0) {
                    int i16 = l2.i(bArr, i6, k2Var);
                    int i17 = k2Var.f2912a;
                    m3 C = C(i13);
                    if (C != null && !C.c(i17)) {
                        H(t6).a(i8, Long.valueOf(i17));
                        return i16;
                    }
                    unsafe.putObject(t6, j6, Integer.valueOf(i17));
                    k6 = i16;
                    unsafe.putInt(t6, j7, i9);
                    return k6;
                }
                return i6;
            case 66:
                if (i10 == 0) {
                    k6 = l2.i(bArr, i6, k2Var);
                    unsafe.putObject(t6, j6, Integer.valueOf(u1.a.R(k2Var.f2912a)));
                    unsafe.putInt(t6, j7, i9);
                    return k6;
                }
                return i6;
            case 67:
                if (i10 == 0) {
                    k6 = l2.k(bArr, i6, k2Var);
                    unsafe.putObject(t6, j6, Long.valueOf(u1.a.E(k2Var.f2913b)));
                    unsafe.putInt(t6, j7, i9);
                    return k6;
                }
                return i6;
            case 68:
                if (i10 == 3) {
                    k6 = l2.f(p(i13), bArr, i6, i7, (i8 & (-8)) | 4, k2Var);
                    Object object2 = unsafe.getInt(t6, j7) == i9 ? unsafe.getObject(t6, j6) : null;
                    if (object2 == null) {
                        unsafe.putObject(t6, j6, k2Var.f2914c);
                    } else {
                        unsafe.putObject(t6, j6, l3.b(object2, k2Var.f2914c));
                    }
                    unsafe.putInt(t6, j7, i9);
                    return k6;
                }
                return i6;
            default:
                return i6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00de, code lost:
        if (r3 != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01f3, code lost:
        if (r3 != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01f6, code lost:
        r8 = 1237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01f8, code lost:
        r3 = r8;
     */
    @Override // n1.e5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int g(T r11) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.r4.g(java.lang.Object):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // n1.e5
    public final boolean h(T t6) {
        boolean z5;
        boolean z6;
        int i6 = 0;
        int i7 = 1048575;
        int i8 = 0;
        while (true) {
            boolean z7 = true;
            if (i6 < this.f3041i) {
                int i9 = this.f3040h[i6];
                int i10 = this.f3034a[i9];
                int E = E(i9);
                int i11 = this.f3034a[i9 + 2];
                int i12 = i11 & 1048575;
                int i13 = 1 << (i11 >>> 20);
                if (i12 != i7) {
                    if (i12 != 1048575) {
                        i8 = f3033q.getInt(t6, i12);
                    }
                    i7 = i12;
                }
                if ((268435456 & E) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    if (i7 == 1048575) {
                        z6 = u(i9, t6);
                    } else if ((i8 & i13) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (!z6) {
                        return false;
                    }
                }
                int i14 = (267386880 & E) >>> 20;
                if (i14 != 9 && i14 != 17) {
                    if (i14 != 27) {
                        if (i14 != 60 && i14 != 68) {
                            if (i14 != 49) {
                                if (i14 == 50 && !this.f3047o.i(v5.t(t6, E & 1048575)).isEmpty()) {
                                    this.f3047o.j(x(i9));
                                    throw null;
                                }
                            }
                        } else if (v(t6, i10, i9) && !p(i9).h(v5.t(t6, E & 1048575))) {
                            return false;
                        }
                    }
                    List list = (List) v5.t(t6, E & 1048575);
                    if (!list.isEmpty()) {
                        e5 p2 = p(i9);
                        int i15 = 0;
                        while (true) {
                            if (i15 >= list.size()) {
                                break;
                            } else if (!p2.h(list.get(i15))) {
                                z7 = false;
                                break;
                            } else {
                                i15++;
                            }
                        }
                    }
                    if (!z7) {
                        return false;
                    }
                } else {
                    if (i7 == 1048575) {
                        z7 = u(i9, t6);
                    } else if ((i8 & i13) == 0) {
                        z7 = false;
                    }
                    if (z7 && !p(i9).h(v5.t(t6, E & 1048575))) {
                        return false;
                    }
                }
                i6++;
            } else if (this.f3038f && !this.f3046n.b(t6).k()) {
                return false;
            } else {
                return true;
            }
        }
    }

    @Override // n1.e5
    public final void i(T t6) {
        int i6;
        int i7 = this.f3041i;
        while (true) {
            i6 = this.f3042j;
            if (i7 >= i6) {
                break;
            }
            long E = E(this.f3040h[i7]) & 1048575;
            Object t7 = v5.t(t6, E);
            if (t7 != null) {
                v5.i(E, t6, this.f3047o.k(t7));
            }
            i7++;
        }
        int length = this.f3040h.length;
        while (i6 < length) {
            this.f3044l.b(t6, this.f3040h[i6]);
            i6++;
        }
        this.f3045m.h(t6);
        if (this.f3038f) {
            this.f3046n.g(t6);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // n1.e5
    public final int j(T t6) {
        int i6;
        int i7;
        int O;
        int I;
        int V;
        int J;
        int M;
        int X;
        int g02;
        int O2;
        int M2;
        int X2;
        int g03;
        if (this.f3039g) {
            Unsafe unsafe = f3033q;
            int i8 = 0;
            for (int i9 = 0; i9 < this.f3034a.length; i9 += 3) {
                int E = E(i9);
                int i10 = (E & 267386880) >>> 20;
                int i11 = this.f3034a[i9];
                long j6 = E & 1048575;
                if (i10 >= d3.f2787b.a() && i10 <= d3.f2788c.a()) {
                    int i12 = this.f3034a[i9 + 2];
                }
                switch (i10) {
                    case 0:
                        if (u(i9, t6)) {
                            O2 = s2.O(i11);
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (u(i9, t6)) {
                            O2 = s2.I(i11);
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (u(i9, t6)) {
                            O2 = s2.V(i11, v5.k(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (u(i9, t6)) {
                            O2 = s2.Y(i11, v5.k(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (u(i9, t6)) {
                            O2 = s2.c0(i11, v5.b(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (u(i9, t6)) {
                            O2 = s2.e0(i11);
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (u(i9, t6)) {
                            O2 = s2.j0(i11);
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (u(i9, t6)) {
                            O2 = s2.P(i11);
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (u(i9, t6)) {
                            Object t7 = v5.t(t6, j6);
                            if (t7 instanceof o2) {
                                O2 = s2.Q(i11, (o2) t7);
                            } else {
                                O2 = s2.J(i11, (String) t7);
                            }
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (u(i9, t6)) {
                            O2 = g5.c(i11, p(i9), v5.t(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (u(i9, t6)) {
                            O2 = s2.Q(i11, (o2) v5.t(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (u(i9, t6)) {
                            O2 = s2.f0(i11, v5.b(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (u(i9, t6)) {
                            O2 = s2.l0(i11, v5.b(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case ModuleDescriptor.MODULE_VERSION /* 13 */:
                        if (u(i9, t6)) {
                            O2 = s2.k0(i11);
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case Constants.MIN_SDK_VERSION /* 14 */:
                        if (u(i9, t6)) {
                            O2 = s2.h0(i11);
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (u(i9, t6)) {
                            O2 = s2.i0(i11, v5.b(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case CommonUtils.DEVICE_STATE_VENDORINTERNAL /* 16 */:
                        if (u(i9, t6)) {
                            O2 = s2.d0(i11, v5.k(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (u(i9, t6)) {
                            O2 = s2.R(i11, (n4) v5.t(t6, j6), p(i9));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        O2 = g5.L(i11, n(t6, j6));
                        i8 += O2;
                        break;
                    case 19:
                        O2 = g5.I(i11, n(t6, j6));
                        i8 += O2;
                        break;
                    case 20:
                        O2 = g5.a(i11, n(t6, j6));
                        i8 += O2;
                        break;
                    case 21:
                        O2 = g5.m(i11, n(t6, j6));
                        i8 += O2;
                        break;
                    case Constants.ENDHDR /* 22 */:
                        O2 = g5.z(i11, n(t6, j6));
                        i8 += O2;
                        break;
                    case 23:
                        O2 = g5.L(i11, n(t6, j6));
                        i8 += O2;
                        break;
                    case 24:
                        O2 = g5.I(i11, n(t6, j6));
                        i8 += O2;
                        break;
                    case 25:
                        O2 = g5.O(i11, n(t6, j6));
                        i8 += O2;
                        break;
                    case 26:
                        O2 = g5.e(n(t6, j6), i11);
                        i8 += O2;
                        break;
                    case 27:
                        O2 = g5.b(i11, n(t6, j6), p(i9));
                        i8 += O2;
                        break;
                    case 28:
                        O2 = g5.p(n(t6, j6), i11);
                        i8 += O2;
                        break;
                    case 29:
                        O2 = g5.C(i11, n(t6, j6));
                        i8 += O2;
                        break;
                    case 30:
                        O2 = g5.w(i11, n(t6, j6));
                        i8 += O2;
                        break;
                    case 31:
                        O2 = g5.I(i11, n(t6, j6));
                        i8 += O2;
                        break;
                    case CommonUtils.DEVICE_STATE_COMPROMISEDLIBRARIES /* 32 */:
                        O2 = g5.L(i11, n(t6, j6));
                        i8 += O2;
                        break;
                    case 33:
                        O2 = g5.F(i11, n(t6, j6));
                        i8 += O2;
                        break;
                    case 34:
                        O2 = g5.t(i11, n(t6, j6));
                        i8 += O2;
                        break;
                    case 35:
                        M2 = g5.M((List) unsafe.getObject(t6, j6));
                        if (M2 > 0) {
                            X2 = s2.X(i11);
                            g03 = s2.g0(M2);
                            i8 += g03 + X2 + M2;
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        M2 = g5.J((List) unsafe.getObject(t6, j6));
                        if (M2 > 0) {
                            X2 = s2.X(i11);
                            g03 = s2.g0(M2);
                            i8 += g03 + X2 + M2;
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        M2 = g5.d((List) unsafe.getObject(t6, j6));
                        if (M2 > 0) {
                            X2 = s2.X(i11);
                            g03 = s2.g0(M2);
                            i8 += g03 + X2 + M2;
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        M2 = g5.o((List) unsafe.getObject(t6, j6));
                        if (M2 > 0) {
                            X2 = s2.X(i11);
                            g03 = s2.g0(M2);
                            i8 += g03 + X2 + M2;
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        M2 = g5.A((List) unsafe.getObject(t6, j6));
                        if (M2 > 0) {
                            X2 = s2.X(i11);
                            g03 = s2.g0(M2);
                            i8 += g03 + X2 + M2;
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        M2 = g5.M((List) unsafe.getObject(t6, j6));
                        if (M2 > 0) {
                            X2 = s2.X(i11);
                            g03 = s2.g0(M2);
                            i8 += g03 + X2 + M2;
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        M2 = g5.J((List) unsafe.getObject(t6, j6));
                        if (M2 > 0) {
                            X2 = s2.X(i11);
                            g03 = s2.g0(M2);
                            i8 += g03 + X2 + M2;
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        M2 = g5.P((List) unsafe.getObject(t6, j6));
                        if (M2 > 0) {
                            X2 = s2.X(i11);
                            g03 = s2.g0(M2);
                            i8 += g03 + X2 + M2;
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        M2 = g5.D((List) unsafe.getObject(t6, j6));
                        if (M2 > 0) {
                            X2 = s2.X(i11);
                            g03 = s2.g0(M2);
                            i8 += g03 + X2 + M2;
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        M2 = g5.x((List) unsafe.getObject(t6, j6));
                        if (M2 > 0) {
                            X2 = s2.X(i11);
                            g03 = s2.g0(M2);
                            i8 += g03 + X2 + M2;
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        M2 = g5.J((List) unsafe.getObject(t6, j6));
                        if (M2 > 0) {
                            X2 = s2.X(i11);
                            g03 = s2.g0(M2);
                            i8 += g03 + X2 + M2;
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        M2 = g5.M((List) unsafe.getObject(t6, j6));
                        if (M2 > 0) {
                            X2 = s2.X(i11);
                            g03 = s2.g0(M2);
                            i8 += g03 + X2 + M2;
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        M2 = g5.G((List) unsafe.getObject(t6, j6));
                        if (M2 > 0) {
                            X2 = s2.X(i11);
                            g03 = s2.g0(M2);
                            i8 += g03 + X2 + M2;
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        M2 = g5.u((List) unsafe.getObject(t6, j6));
                        if (M2 > 0) {
                            X2 = s2.X(i11);
                            g03 = s2.g0(M2);
                            i8 += g03 + X2 + M2;
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        O2 = g5.n(i11, n(t6, j6), p(i9));
                        i8 += O2;
                        break;
                    case 50:
                        this.f3047o.mo2a(v5.t(t6, j6), x(i9));
                        O2 = 0;
                        i8 += O2;
                        break;
                    case 51:
                        if (v(t6, i11, i9)) {
                            O2 = s2.O(i11);
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (v(t6, i11, i9)) {
                            O2 = s2.I(i11);
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (v(t6, i11, i9)) {
                            O2 = s2.V(i11, G(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (v(t6, i11, i9)) {
                            O2 = s2.Y(i11, G(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (v(t6, i11, i9)) {
                            O2 = s2.c0(i11, F(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (v(t6, i11, i9)) {
                            O2 = s2.e0(i11);
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (v(t6, i11, i9)) {
                            O2 = s2.j0(i11);
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (v(t6, i11, i9)) {
                            O2 = s2.P(i11);
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (v(t6, i11, i9)) {
                            Object t8 = v5.t(t6, j6);
                            if (t8 instanceof o2) {
                                O2 = s2.Q(i11, (o2) t8);
                            } else {
                                O2 = s2.J(i11, (String) t8);
                            }
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (v(t6, i11, i9)) {
                            O2 = g5.c(i11, p(i9), v5.t(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (v(t6, i11, i9)) {
                            O2 = s2.Q(i11, (o2) v5.t(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (v(t6, i11, i9)) {
                            O2 = s2.f0(i11, F(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (v(t6, i11, i9)) {
                            O2 = s2.l0(i11, F(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (v(t6, i11, i9)) {
                            O2 = s2.k0(i11);
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (v(t6, i11, i9)) {
                            O2 = s2.h0(i11);
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (v(t6, i11, i9)) {
                            O2 = s2.i0(i11, F(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (v(t6, i11, i9)) {
                            O2 = s2.d0(i11, G(t6, j6));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (v(t6, i11, i9)) {
                            O2 = s2.R(i11, (n4) v5.t(t6, j6), p(i9));
                            i8 += O2;
                            break;
                        } else {
                            break;
                        }
                }
            }
            p5<?, ?> p5Var = this.f3045m;
            return p5Var.j(p5Var.e(t6)) + i8;
        }
        Unsafe unsafe2 = f3033q;
        int i13 = 0;
        int i14 = 1048575;
        int i15 = 0;
        for (int i16 = 0; i16 < this.f3034a.length; i16 += 3) {
            int E2 = E(i16);
            int[] iArr = this.f3034a;
            int i17 = iArr[i16];
            int i18 = (E2 & 267386880) >>> 20;
            if (i18 <= 17) {
                int i19 = iArr[i16 + 2];
                int i20 = i19 & 1048575;
                i6 = 1 << (i19 >>> 20);
                if (i20 != i14) {
                    i15 = unsafe2.getInt(t6, i20);
                    i14 = i20;
                }
            } else {
                i6 = 0;
            }
            long j7 = E2 & 1048575;
            switch (i18) {
                case 0:
                    if ((i15 & i6) != 0) {
                        O = s2.O(i17);
                        i7 = O + i13;
                        i13 = i7;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i15 & i6) != 0) {
                        I = s2.I(i17);
                        i13 += I;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i6 & i15) != 0) {
                        V = s2.V(i17, unsafe2.getLong(t6, j7));
                        i13 += V;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i6 & i15) != 0) {
                        V = s2.Y(i17, unsafe2.getLong(t6, j7));
                        i13 += V;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i6 & i15) != 0) {
                        V = s2.c0(i17, unsafe2.getInt(t6, j7));
                        i13 += V;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i15 & i6) != 0) {
                        V = s2.e0(i17);
                        i13 += V;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i15 & i6) != 0) {
                        I = s2.j0(i17);
                        i13 += I;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i15 & i6) != 0) {
                        O = s2.P(i17);
                        i7 = O + i13;
                        i13 = i7;
                        break;
                    }
                    i7 = i13;
                    i13 = i7;
                case 8:
                    if ((i15 & i6) != 0) {
                        Object object = unsafe2.getObject(t6, j7);
                        if (object instanceof o2) {
                            J = s2.Q(i17, (o2) object);
                        } else {
                            J = s2.J(i17, (String) object);
                        }
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 9:
                    if ((i15 & i6) != 0) {
                        J = g5.c(i17, p(i16), unsafe2.getObject(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 10:
                    if ((i15 & i6) != 0) {
                        J = s2.Q(i17, (o2) unsafe2.getObject(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 11:
                    if ((i15 & i6) != 0) {
                        J = s2.f0(i17, unsafe2.getInt(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 12:
                    if ((i15 & i6) != 0) {
                        J = s2.l0(i17, unsafe2.getInt(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 13 */:
                    if ((i15 & i6) != 0) {
                        J = s2.k0(i17);
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case Constants.MIN_SDK_VERSION /* 14 */:
                    if ((i15 & i6) != 0) {
                        J = s2.h0(i17);
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 15:
                    if ((i15 & i6) != 0) {
                        J = s2.i0(i17, unsafe2.getInt(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case CommonUtils.DEVICE_STATE_VENDORINTERNAL /* 16 */:
                    if ((i15 & i6) != 0) {
                        J = s2.d0(i17, unsafe2.getLong(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 17:
                    if ((i15 & i6) != 0) {
                        J = s2.R(i17, (n4) unsafe2.getObject(t6, j7), p(i16));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 18:
                    J = g5.L(i17, (List) unsafe2.getObject(t6, j7));
                    i13 += J;
                    i7 = i13;
                    i13 = i7;
                    break;
                case 19:
                    V = g5.I(i17, (List) unsafe2.getObject(t6, j7));
                    i13 += V;
                    break;
                case 20:
                    V = g5.a(i17, (List) unsafe2.getObject(t6, j7));
                    i13 += V;
                    break;
                case 21:
                    V = g5.m(i17, (List) unsafe2.getObject(t6, j7));
                    i13 += V;
                    break;
                case Constants.ENDHDR /* 22 */:
                    V = g5.z(i17, (List) unsafe2.getObject(t6, j7));
                    i13 += V;
                    break;
                case 23:
                    V = g5.L(i17, (List) unsafe2.getObject(t6, j7));
                    i13 += V;
                    break;
                case 24:
                    V = g5.I(i17, (List) unsafe2.getObject(t6, j7));
                    i13 += V;
                    break;
                case 25:
                    V = g5.O(i17, (List) unsafe2.getObject(t6, j7));
                    i13 += V;
                    break;
                case 26:
                    J = g5.e((List) unsafe2.getObject(t6, j7), i17);
                    i13 += J;
                    i7 = i13;
                    i13 = i7;
                    break;
                case 27:
                    J = g5.b(i17, (List) unsafe2.getObject(t6, j7), p(i16));
                    i13 += J;
                    i7 = i13;
                    i13 = i7;
                    break;
                case 28:
                    J = g5.p((List) unsafe2.getObject(t6, j7), i17);
                    i13 += J;
                    i7 = i13;
                    i13 = i7;
                    break;
                case 29:
                    J = g5.C(i17, (List) unsafe2.getObject(t6, j7));
                    i13 += J;
                    i7 = i13;
                    i13 = i7;
                    break;
                case 30:
                    V = g5.w(i17, (List) unsafe2.getObject(t6, j7));
                    i13 += V;
                    break;
                case 31:
                    V = g5.I(i17, (List) unsafe2.getObject(t6, j7));
                    i13 += V;
                    break;
                case CommonUtils.DEVICE_STATE_COMPROMISEDLIBRARIES /* 32 */:
                    V = g5.L(i17, (List) unsafe2.getObject(t6, j7));
                    i13 += V;
                    break;
                case 33:
                    V = g5.F(i17, (List) unsafe2.getObject(t6, j7));
                    i13 += V;
                    break;
                case 34:
                    V = g5.t(i17, (List) unsafe2.getObject(t6, j7));
                    i13 += V;
                    break;
                case 35:
                    M = g5.M((List) unsafe2.getObject(t6, j7));
                    if (M > 0) {
                        X = s2.X(i17);
                        g02 = s2.g0(M);
                        i13 += g02 + X + M;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 36:
                    M = g5.J((List) unsafe2.getObject(t6, j7));
                    if (M > 0) {
                        X = s2.X(i17);
                        g02 = s2.g0(M);
                        i13 += g02 + X + M;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 37:
                    M = g5.d((List) unsafe2.getObject(t6, j7));
                    if (M > 0) {
                        X = s2.X(i17);
                        g02 = s2.g0(M);
                        i13 += g02 + X + M;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 38:
                    M = g5.o((List) unsafe2.getObject(t6, j7));
                    if (M > 0) {
                        X = s2.X(i17);
                        g02 = s2.g0(M);
                        i13 += g02 + X + M;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 39:
                    M = g5.A((List) unsafe2.getObject(t6, j7));
                    if (M > 0) {
                        X = s2.X(i17);
                        g02 = s2.g0(M);
                        i13 += g02 + X + M;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 40:
                    M = g5.M((List) unsafe2.getObject(t6, j7));
                    if (M > 0) {
                        X = s2.X(i17);
                        g02 = s2.g0(M);
                        i13 += g02 + X + M;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 41:
                    M = g5.J((List) unsafe2.getObject(t6, j7));
                    if (M > 0) {
                        X = s2.X(i17);
                        g02 = s2.g0(M);
                        i13 += g02 + X + M;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 42:
                    M = g5.P((List) unsafe2.getObject(t6, j7));
                    if (M > 0) {
                        X = s2.X(i17);
                        g02 = s2.g0(M);
                        i13 += g02 + X + M;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 43:
                    M = g5.D((List) unsafe2.getObject(t6, j7));
                    if (M > 0) {
                        X = s2.X(i17);
                        g02 = s2.g0(M);
                        i13 += g02 + X + M;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 44:
                    M = g5.x((List) unsafe2.getObject(t6, j7));
                    if (M > 0) {
                        X = s2.X(i17);
                        g02 = s2.g0(M);
                        i13 += g02 + X + M;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 45:
                    M = g5.J((List) unsafe2.getObject(t6, j7));
                    if (M > 0) {
                        X = s2.X(i17);
                        g02 = s2.g0(M);
                        i13 += g02 + X + M;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 46:
                    M = g5.M((List) unsafe2.getObject(t6, j7));
                    if (M > 0) {
                        X = s2.X(i17);
                        g02 = s2.g0(M);
                        i13 += g02 + X + M;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 47:
                    M = g5.G((List) unsafe2.getObject(t6, j7));
                    if (M > 0) {
                        X = s2.X(i17);
                        g02 = s2.g0(M);
                        i13 += g02 + X + M;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 48:
                    M = g5.u((List) unsafe2.getObject(t6, j7));
                    if (M > 0) {
                        X = s2.X(i17);
                        g02 = s2.g0(M);
                        i13 += g02 + X + M;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 49:
                    J = g5.n(i17, (List) unsafe2.getObject(t6, j7), p(i16));
                    i13 += J;
                    i7 = i13;
                    i13 = i7;
                    break;
                case 50:
                    this.f3047o.mo2a(unsafe2.getObject(t6, j7), x(i16));
                    J = 0;
                    i13 += J;
                    i7 = i13;
                    i13 = i7;
                    break;
                case 51:
                    if (v(t6, i17, i16)) {
                        J = s2.O(i17);
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 52:
                    if (v(t6, i17, i16)) {
                        J = s2.I(i17);
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 53:
                    if (v(t6, i17, i16)) {
                        J = s2.V(i17, G(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 54:
                    if (v(t6, i17, i16)) {
                        J = s2.Y(i17, G(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 55:
                    if (v(t6, i17, i16)) {
                        J = s2.c0(i17, F(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 56:
                    if (v(t6, i17, i16)) {
                        J = s2.e0(i17);
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 57:
                    if (v(t6, i17, i16)) {
                        J = s2.j0(i17);
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 58:
                    if (v(t6, i17, i16)) {
                        J = s2.P(i17);
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 59:
                    if (v(t6, i17, i16)) {
                        Object object2 = unsafe2.getObject(t6, j7);
                        if (object2 instanceof o2) {
                            J = s2.Q(i17, (o2) object2);
                        } else {
                            J = s2.J(i17, (String) object2);
                        }
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 60:
                    if (v(t6, i17, i16)) {
                        J = g5.c(i17, p(i16), unsafe2.getObject(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 61:
                    if (v(t6, i17, i16)) {
                        J = s2.Q(i17, (o2) unsafe2.getObject(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 62:
                    if (v(t6, i17, i16)) {
                        J = s2.f0(i17, F(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 63:
                    if (v(t6, i17, i16)) {
                        J = s2.l0(i17, F(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 64:
                    if (v(t6, i17, i16)) {
                        J = s2.k0(i17);
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 65:
                    if (v(t6, i17, i16)) {
                        J = s2.h0(i17);
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 66:
                    if (v(t6, i17, i16)) {
                        J = s2.i0(i17, F(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 67:
                    if (v(t6, i17, i16)) {
                        J = s2.d0(i17, G(t6, j7));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                case 68:
                    if (v(t6, i17, i16)) {
                        J = s2.R(i17, (n4) unsafe2.getObject(t6, j7), p(i16));
                        i13 += J;
                    }
                    i7 = i13;
                    i13 = i7;
                    break;
                default:
                    i7 = i13;
                    i13 = i7;
                    break;
            }
        }
        p5<?, ?> p5Var2 = this.f3045m;
        int j8 = p5Var2.j(p5Var2.e(t6)) + i13;
        if (this.f3038f) {
            y2<?> b6 = this.f3046n.b(t6);
            int i21 = 0;
            for (int i22 = 0; i22 < b6.f3167a.e(); i22++) {
                Map.Entry<?, Object> d2 = b6.f3167a.d(i22);
                i21 += y2.a((a3) d2.getKey(), d2.getValue());
            }
            for (Map.Entry<?, Object> entry : b6.f3167a.g()) {
                i21 += y2.a((a3) entry.getKey(), entry.getValue());
            }
            return j8 + i21;
        }
        return j8;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x0231 -> B:116:0x0232). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0169 -> B:67:0x016a). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x01e3 -> B:96:0x01e4). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int k(T r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, n1.k2 r29) {
        /*
            Method dump skipped, instructions count: 1124
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.r4.k(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, n1.k2):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x0506, code lost:
        if (r6 == 1048575) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0508, code lost:
        r27.putInt(r15, r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x050e, code lost:
        r3 = r4.f3041i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0512, code lost:
        if (r3 >= r4.f3042j) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0514, code lost:
        r5 = r4.f3040h[r3];
        r6 = r4.f3045m;
        r7 = r4.f3034a[r5];
        r7 = n1.v5.t(r15, r4.E(r5) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0528, code lost:
        if (r7 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x052b, code lost:
        r10 = r4.C(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x052f, code lost:
        if (r10 != null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0532, code lost:
        r7 = r4.f3047o.g(r7);
        r4.f3047o.j(r4.x(r5));
        r5 = r7.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x054d, code lost:
        if (r5.hasNext() == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x054f, code lost:
        r7 = (java.util.Map.Entry) r5.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0563, code lost:
        if (r10.c(((java.lang.Integer) r7.getValue()).intValue()) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0566, code lost:
        r6.a();
        r7.getKey();
        r7.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x056f, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0570, code lost:
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0573, code lost:
        if (r1 != 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0575, code lost:
        if (r0 != r14) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x057c, code lost:
        throw n1.p3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x057d, code lost:
        if (r0 > r14) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x057f, code lost:
        if (r9 != r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0581, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0586, code lost:
        throw n1.p3.c();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int l(T r31, byte[] r32, int r33, int r34, int r35, n1.k2 r36) {
        /*
            Method dump skipped, instructions count: 1456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.r4.l(java.lang.Object, byte[], int, int, int, n1.k2):int");
    }

    public final e5 p(int i6) {
        int i7 = (i6 / 3) << 1;
        Object[] objArr = this.f3035b;
        e5 e5Var = (e5) objArr[i7];
        if (e5Var != null) {
            return e5Var;
        }
        e5<T> a6 = c5.f2771c.a((Class) objArr[i7 + 1]);
        this.f3035b[i7] = a6;
        return a6;
    }

    public final void q(int i6, Object obj, Object obj2) {
        long E = E(i6) & 1048575;
        if (!u(i6, obj2)) {
            return;
        }
        Object t6 = v5.t(obj, E);
        Object t7 = v5.t(obj2, E);
        if (t6 != null && t7 != null) {
            v5.i(E, obj, l3.b(t6, t7));
            y(i6, obj);
        } else if (t7 != null) {
            v5.i(E, obj, t7);
            y(i6, obj);
        }
    }

    public final void s(Object obj, byte[] bArr, int i6, int i7, int i8, long j6, k2 k2Var) {
        Unsafe unsafe = f3033q;
        Object x5 = x(i8);
        Object object = unsafe.getObject(obj, j6);
        if (this.f3047o.h(object)) {
            i4 f6 = this.f3047o.f();
            this.f3047o.a((Object) f6, object);
            unsafe.putObject(obj, j6, f6);
            object = f6;
        }
        this.f3047o.j(x5);
        this.f3047o.g(object);
        int i9 = l2.i(bArr, i6, k2Var);
        int i10 = k2Var.f2912a;
        if (i10 >= 0 && i10 <= i7 - i9) {
            throw null;
        }
        throw p3.a();
    }

    public final void t(t2 t2Var, int i6, Object obj, int i7) {
        if (obj != null) {
            this.f3047o.j(x(i7));
            i4 i8 = this.f3047o.i(obj);
            t2Var.getClass();
            Iterator it = i8.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                t2Var.f3069a.A(i6, 2);
                entry.getKey();
                entry.getValue();
                throw null;
            }
        }
    }

    public final boolean u(int i6, Object obj) {
        int i7 = this.f3034a[i6 + 2];
        long j6 = i7 & 1048575;
        if (j6 == 1048575) {
            int E = E(i6);
            long j7 = E & 1048575;
            switch ((E & 267386880) >>> 20) {
                case 0:
                    if (v5.s(obj, j7) == 0.0d) {
                        return false;
                    }
                    return true;
                case 1:
                    if (v5.p(obj, j7) == 0.0f) {
                        return false;
                    }
                    return true;
                case 2:
                    if (v5.k(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (v5.k(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (v5.b(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 5:
                    if (v5.k(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 6:
                    if (v5.b(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 7:
                    return v5.o(obj, j7);
                case 8:
                    Object t6 = v5.t(obj, j7);
                    if (t6 instanceof String) {
                        if (((String) t6).isEmpty()) {
                            return false;
                        }
                        return true;
                    } else if (t6 instanceof o2) {
                        if (o2.f2978b.equals(t6)) {
                            return false;
                        }
                        return true;
                    } else {
                        throw new IllegalArgumentException();
                    }
                case 9:
                    if (v5.t(obj, j7) == null) {
                        return false;
                    }
                    return true;
                case 10:
                    if (o2.f2978b.equals(v5.t(obj, j7))) {
                        return false;
                    }
                    return true;
                case 11:
                    if (v5.b(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 12:
                    if (v5.b(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case ModuleDescriptor.MODULE_VERSION /* 13 */:
                    if (v5.b(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case Constants.MIN_SDK_VERSION /* 14 */:
                    if (v5.k(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (v5.b(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case CommonUtils.DEVICE_STATE_VENDORINTERNAL /* 16 */:
                    if (v5.k(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 17:
                    if (v5.t(obj, j7) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i7 >>> 20)) & v5.b(obj, j6)) == 0) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean v(T t6, int i6, int i7) {
        if (v5.b(t6, this.f3034a[i7 + 2] & 1048575) == i6) {
            return true;
        }
        return false;
    }

    public final int w(int i6, int i7) {
        int length = (this.f3034a.length / 3) - 1;
        while (i7 <= length) {
            int i8 = (length + i7) >>> 1;
            int i9 = i8 * 3;
            int i10 = this.f3034a[i9];
            if (i6 == i10) {
                return i9;
            }
            if (i6 < i10) {
                length = i8 - 1;
            } else {
                i7 = i8 + 1;
            }
        }
        return -1;
    }

    public final Object x(int i6) {
        return this.f3035b[(i6 / 3) << 1];
    }

    public final void y(int i6, Object obj) {
        int i7 = this.f3034a[i6 + 2];
        long j6 = 1048575 & i7;
        if (j6 == 1048575) {
            return;
        }
        v5.h((1 << (i7 >>> 20)) | v5.b(obj, j6), j6, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(int i6, Object obj, Object obj2) {
        int E = E(i6);
        int i7 = this.f3034a[i6];
        long j6 = E & 1048575;
        if (!v(obj2, i7, i6)) {
            return;
        }
        Object t6 = v5.t(obj, j6);
        Object t7 = v5.t(obj2, j6);
        if (t6 != null && t7 != null) {
            v5.i(j6, obj, l3.b(t6, t7));
            A(obj, i7, i6);
        } else if (t7 != null) {
            v5.i(j6, obj, t7);
            A(obj, i7, i6);
        }
    }
}
