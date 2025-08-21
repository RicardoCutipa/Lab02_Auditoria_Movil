package n1;

import com.bytedance.boost_multidex.Constants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import n1.a3;
import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class y2<T extends a3<T>> {

    /* renamed from: d  reason: collision with root package name */
    public static final y2 f3166d = new y2(0);

    /* renamed from: a  reason: collision with root package name */
    public final f5<T, Object> f3167a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3168b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3169c;

    public y2() {
        int i6 = f5.f2812g;
        this.f3167a = new h5(16);
    }

    public static int a(a3<?> a3Var, Object obj) {
        a6 b6 = a3Var.b();
        int a6 = a3Var.a();
        if (a3Var.d()) {
            int i6 = 0;
            if (a3Var.e()) {
                for (Object obj2 : (List) obj) {
                    i6 += f(b6, obj2);
                }
                return s2.g0(i6) + s2.X(a6) + i6;
            }
            for (Object obj3 : (List) obj) {
                i6 += b(b6, a6, obj3);
            }
            return i6;
        }
        return b(b6, a6, obj);
    }

    public static int b(a6 a6Var, int i6, Object obj) {
        int X = s2.X(i6);
        if (a6Var == a6.f2726k) {
            n4 n4Var = (n4) obj;
            if (n4Var instanceof h2) {
                h2 h2Var = (h2) n4Var;
            }
            X <<= 1;
        }
        return f(a6Var, obj) + X;
    }

    public static Object c(Object obj) {
        if (obj instanceof v4) {
            return ((v4) obj).a();
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }
        return obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
        if ((r3 instanceof n1.k3) == false) goto L3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
        if ((r3 instanceof byte[]) == false) goto L3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
        if ((r3 instanceof n1.t3) == false) goto L3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d(n1.a6 r2, java.lang.Object r3) {
        /*
            java.nio.charset.Charset r0 = n1.l3.f2928a
            r3.getClass()
            int[] r0 = n1.b3.f2748a
            n1.f6 r2 = r2.f2736a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 0
            switch(r2) {
                case 1: goto L40;
                case 2: goto L3d;
                case 3: goto L3a;
                case 4: goto L37;
                case 5: goto L34;
                case 6: goto L31;
                case 7: goto L28;
                case 8: goto L1f;
                case 9: goto L16;
                default: goto L14;
            }
        L14:
            r0 = 0
            goto L42
        L16:
            boolean r2 = r3 instanceof n1.n4
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof n1.t3
            if (r2 == 0) goto L14
            goto L42
        L1f:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof n1.k3
            if (r2 == 0) goto L14
            goto L42
        L28:
            boolean r2 = r3 instanceof n1.o2
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L14
            goto L42
        L31:
            boolean r0 = r3 instanceof java.lang.String
            goto L42
        L34:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L42
        L37:
            boolean r0 = r3 instanceof java.lang.Double
            goto L42
        L3a:
            boolean r0 = r3 instanceof java.lang.Float
            goto L42
        L3d:
            boolean r0 = r3 instanceof java.lang.Long
            goto L42
        L40:
            boolean r0 = r3 instanceof java.lang.Integer
        L42:
            if (r0 == 0) goto L45
            return
        L45:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.y2.d(n1.a6, java.lang.Object):void");
    }

    public static <T extends a3<T>> boolean e(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.c() == f6.f2825j) {
            if (key.d()) {
                for (n4 n4Var : (List) entry.getValue()) {
                    if (!n4Var.b()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof n4) {
                    if (!((n4) value).b()) {
                        return false;
                    }
                } else if (value instanceof t3) {
                    return true;
                } else {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    public static int f(a6 a6Var, Object obj) {
        switch (b3.f2749b[a6Var.ordinal()]) {
            case 1:
                ((Double) obj).doubleValue();
                Logger logger = s2.f3056b;
                return 8;
            case 2:
                ((Float) obj).floatValue();
                Logger logger2 = s2.f3056b;
                return 4;
            case 3:
                return s2.Z(((Long) obj).longValue());
            case 4:
                return s2.Z(((Long) obj).longValue());
            case 5:
                return s2.b0(((Integer) obj).intValue());
            case 6:
                ((Long) obj).longValue();
                Logger logger3 = s2.f3056b;
                return 8;
            case 7:
                ((Integer) obj).intValue();
                Logger logger4 = s2.f3056b;
                return 4;
            case 8:
                ((Boolean) obj).booleanValue();
                Logger logger5 = s2.f3056b;
                return 1;
            case 9:
                Logger logger6 = s2.f3056b;
                return ((n4) obj).d();
            case 10:
                if (obj instanceof t3) {
                    return s2.x((t3) obj);
                }
                Logger logger7 = s2.f3056b;
                int d2 = ((n4) obj).d();
                return s2.g0(d2) + d2;
            case 11:
                if (obj instanceof o2) {
                    Logger logger8 = s2.f3056b;
                    int n6 = ((o2) obj).n();
                    return s2.g0(n6) + n6;
                }
                return s2.K((String) obj);
            case 12:
                if (obj instanceof o2) {
                    Logger logger9 = s2.f3056b;
                    int n7 = ((o2) obj).n();
                    return s2.g0(n7) + n7;
                }
                Logger logger10 = s2.f3056b;
                int length = ((byte[]) obj).length;
                return s2.g0(length) + length;
            case ModuleDescriptor.MODULE_VERSION /* 13 */:
                return s2.g0(((Integer) obj).intValue());
            case Constants.MIN_SDK_VERSION /* 14 */:
                ((Integer) obj).intValue();
                Logger logger11 = s2.f3056b;
                return 4;
            case 15:
                ((Long) obj).longValue();
                Logger logger12 = s2.f3056b;
                return 8;
            case CommonUtils.DEVICE_STATE_VENDORINTERNAL /* 16 */:
                int intValue = ((Integer) obj).intValue();
                return s2.g0((intValue >> 31) ^ (intValue << 1));
            case 17:
                long longValue = ((Long) obj).longValue();
                return s2.Z((longValue >> 63) ^ (longValue << 1));
            case 18:
                if (obj instanceof k3) {
                    return s2.b0(((k3) obj).a());
                }
                return s2.b0(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int i(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.c() == f6.f2825j && !key.d() && !key.e()) {
            if (value instanceof t3) {
                int f02 = s2.f0(2, entry.getKey().a()) + (s2.X(1) << 1);
                int X = s2.X(3);
                int a6 = ((t3) value).a();
                return s2.g0(a6) + a6 + X + f02;
            }
            int f03 = s2.f0(2, entry.getKey().a()) + (s2.X(1) << 1);
            int X2 = s2.X(3);
            int d2 = ((n4) value).d();
            return s2.g0(d2) + d2 + X2 + f03;
        }
        return a(key, value);
    }

    public final /* synthetic */ Object clone() {
        y2 y2Var = new y2();
        for (int i6 = 0; i6 < this.f3167a.e(); i6++) {
            Map.Entry<T, Object> d2 = this.f3167a.d(i6);
            y2Var.h(d2.getKey(), d2.getValue());
        }
        for (Map.Entry<T, Object> entry : this.f3167a.g()) {
            y2Var.h(entry.getKey(), entry.getValue());
        }
        y2Var.f3169c = this.f3169c;
        return y2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y2)) {
            return false;
        }
        return this.f3167a.equals(((y2) obj).f3167a);
    }

    public final void g(Map.Entry<T, Object> entry) {
        Object m6;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (!(value instanceof t3)) {
            if (key.d()) {
                Object obj = this.f3167a.get(key);
                if (!(obj instanceof t3)) {
                    if (obj == null) {
                        obj = new ArrayList();
                    }
                    for (Object obj2 : (List) value) {
                        ((List) obj).add(c(obj2));
                    }
                    this.f3167a.put(key, obj);
                    return;
                }
                t3 t3Var = (t3) obj;
                int i6 = t3.f3070c;
                throw new NoSuchMethodError();
            } else if (key.c() == f6.f2825j) {
                Object obj3 = this.f3167a.get(key);
                if (!(obj3 instanceof t3)) {
                    if (obj3 == null) {
                        this.f3167a.put(key, c(value));
                        return;
                    }
                    if (obj3 instanceof v4) {
                        v4 v4Var = (v4) obj3;
                        v4 v4Var2 = (v4) value;
                        m6 = key.mo1a();
                    } else {
                        ((n4) obj3).e();
                        n4 n4Var = (n4) value;
                        m6 = ((i3.a) key.mo0a()).m();
                    }
                    this.f3167a.put(key, m6);
                    return;
                }
                t3 t3Var2 = (t3) obj3;
                int i7 = t3.f3070c;
                throw new NoSuchMethodError();
            } else {
                this.f3167a.put(key, c(value));
                return;
            }
        }
        t3 t3Var3 = (t3) value;
        int i8 = t3.f3070c;
        throw new NoSuchMethodError();
    }

    public final void h(T t6, Object obj) {
        if (t6.d()) {
            if (obj instanceof List) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((List) obj);
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    d(t6.b(), obj2);
                }
                obj = arrayList;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        } else {
            d(t6.b(), obj);
        }
        if (obj instanceof t3) {
            this.f3169c = true;
        }
        this.f3167a.put(t6, obj);
    }

    public final int hashCode() {
        return this.f3167a.hashCode();
    }

    public final Iterator<Map.Entry<T, Object>> j() {
        if (this.f3169c) {
            return new u3(this.f3167a.entrySet().iterator());
        }
        return this.f3167a.entrySet().iterator();
    }

    public final boolean k() {
        for (int i6 = 0; i6 < this.f3167a.e(); i6++) {
            if (!e(this.f3167a.d(i6))) {
                return false;
            }
        }
        for (Map.Entry<T, Object> entry : this.f3167a.g()) {
            if (!e(entry)) {
                return false;
            }
        }
        return true;
    }

    public y2(int i6) {
        int i7 = f5.f2812g;
        h5 h5Var = new h5(0);
        this.f3167a = h5Var;
        if (!this.f3168b) {
            h5Var.c();
            this.f3168b = true;
        }
        if (this.f3168b) {
            return;
        }
        h5Var.c();
        this.f3168b = true;
    }
}
