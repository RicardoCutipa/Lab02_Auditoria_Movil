package com.google.ads.interactivemedia.v3.internal;

import java.util.Arrays;
import java.util.Set;
/* loaded from: classes2.dex */
public abstract class agg<E> extends aga<E> implements Set<E> {
    private transient agb<E> a;

    private static <E> agg<E> a(E e) {
        return new ags(e);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: a */
    public abstract agt<E> iterator();

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public agb<E> e() {
        agb<E> agbVar = this.a;
        if (agbVar == null) {
            agb<E> h = h();
            this.a = h;
            return h;
        }
        return agbVar;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof agg) && g() && ((agg) obj).g() && hashCode() != obj.hashCode()) {
            return false;
        }
        return agk.a(this, obj);
    }

    public boolean g() {
        return false;
    }

    public agb<E> h() {
        return agb.b(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return agk.a(this);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public Object writeReplace() {
        return new agh(toArray());
    }

    private static <E> agg<E> a(int i, Object... objArr) {
        while (i != 0) {
            if (i != 1) {
                int a = a(i);
                Object[] objArr2 = new Object[a];
                int i2 = a - 1;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    Object a2 = agj.a(objArr[i5], i5);
                    int hashCode = a2.hashCode();
                    int b = agj.b(hashCode);
                    while (true) {
                        int i6 = b & i2;
                        Object obj = objArr2[i6];
                        if (obj == null) {
                            objArr[i4] = a2;
                            objArr2[i6] = a2;
                            i3 += hashCode;
                            i4++;
                            break;
                        } else if (!obj.equals(a2)) {
                            b++;
                        }
                    }
                }
                Arrays.fill(objArr, i4, i, (Object) null);
                if (i4 == 1) {
                    return new ags(objArr[0], i3);
                }
                if (a(i4) >= a / 2) {
                    int length = objArr.length;
                    if (i4 < (length >> 1) + (length >> 2)) {
                        objArr = Arrays.copyOf(objArr, i4);
                    }
                    return new agr(objArr, i3, objArr2, i2, i4);
                }
                i = i4;
            } else {
                return a(objArr[0]);
            }
        }
        return agr.a;
    }

    public static int a(int i) {
        int max = Math.max(i, 2);
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1) << 1;
            while (highestOneBit * 0.7d < max) {
                highestOneBit <<= 1;
            }
            return highestOneBit;
        }
        afx.a(max < 1073741824, "collection too large");
        return 1073741824;
    }

    public static <E> agg<E> a(E[] eArr) {
        int length = eArr.length;
        if (length != 0) {
            if (length != 1) {
                return a(eArr.length, (Object[]) eArr.clone());
            }
            return a(eArr[0]);
        }
        return agr.a;
    }
}
