package com.bytedance.adsdk.NP;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class EW<E> implements Collection<E>, Set<E> {
    private static int bTk;
    private static int dZO;
    private static Object[] oA;
    private static Object[] oIF;
    private Jjt<E, E> AJB;
    Object[] EW;
    int NP;
    private int[] seu;
    private static final int[] lc = new int[0];
    private static final Object[] Zd = new Object[0];

    public EW() {
        this(0);
    }

    private int EW(Object obj, int i) {
        int i2 = this.NP;
        if (i2 == 0) {
            return -1;
        }
        int EW = NP.EW(this.seu, i2, i);
        if (EW >= 0 && !obj.equals(this.EW[EW])) {
            int i3 = EW + 1;
            while (i3 < i2 && this.seu[i3] == i) {
                if (obj.equals(this.EW[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = EW - 1; i4 >= 0 && this.seu[i4] == i; i4--) {
                if (obj.equals(this.EW[i4])) {
                    return i4;
                }
            }
            return ~i3;
        }
        return EW;
    }

    private void Zd(int i) {
        if (i == 8) {
            synchronized (EW.class) {
                Object[] objArr = oIF;
                if (objArr != null) {
                    this.EW = objArr;
                    oIF = (Object[]) objArr[0];
                    this.seu = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    dZO--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (EW.class) {
                Object[] objArr2 = oA;
                if (objArr2 != null) {
                    this.EW = objArr2;
                    oA = (Object[]) objArr2[0];
                    this.seu = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    bTk--;
                    return;
                }
            }
        }
        this.seu = new int[i];
        this.EW = new Object[i];
    }

    public E NP(int i) {
        return (E) this.EW[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int EW;
        if (e == null) {
            EW = EW();
            i = 0;
        } else {
            int hashCode = e.hashCode();
            i = hashCode;
            EW = EW(e, hashCode);
        }
        if (EW >= 0) {
            return false;
        }
        int i2 = ~EW;
        int i3 = this.NP;
        int[] iArr = this.seu;
        if (i3 >= iArr.length) {
            int i4 = 8;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.EW;
            Zd(i4);
            int[] iArr2 = this.seu;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.EW, 0, objArr.length);
            }
            EW(iArr, objArr, this.NP);
        }
        int i5 = this.NP;
        if (i2 < i5) {
            int[] iArr3 = this.seu;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.EW;
            System.arraycopy(objArr2, i2, objArr2, i6, this.NP - i2);
        }
        this.seu[i2] = i;
        this.EW[i2] = e;
        this.NP++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        EW(this.NP + collection.size());
        boolean z = false;
        for (E e : collection) {
            z |= add(e);
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.NP;
        if (i != 0) {
            EW(this.seu, this.EW, i);
            this.seu = lc;
            this.EW = Zd;
            this.NP = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (EW(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!contains(it2.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i = 0; i < this.NP; i++) {
                try {
                    if (!set.contains(NP(i))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.seu;
        int i = this.NP;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        if (this.NP <= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return NP().Zd().iterator();
    }

    public E lc(int i) {
        Object[] objArr = this.EW;
        E e = (E) objArr[i];
        int i2 = this.NP;
        if (i2 <= 1) {
            EW(this.seu, objArr, i2);
            this.seu = lc;
            this.EW = Zd;
            this.NP = 0;
        } else {
            int[] iArr = this.seu;
            int i3 = 8;
            if (iArr.length > 8 && i2 < iArr.length / 3) {
                if (i2 > 8) {
                    i3 = i2 + (i2 >> 1);
                }
                Zd(i3);
                this.NP--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.seu, 0, i);
                    System.arraycopy(objArr, 0, this.EW, 0, i);
                }
                int i4 = this.NP;
                if (i < i4) {
                    int i5 = i + 1;
                    System.arraycopy(iArr, i5, this.seu, i, i4 - i);
                    System.arraycopy(objArr, i5, this.EW, i, this.NP - i);
                }
            } else {
                int i6 = i2 - 1;
                this.NP = i6;
                if (i < i6) {
                    int i7 = i + 1;
                    System.arraycopy(iArr, i7, iArr, i, i6 - i);
                    Object[] objArr2 = this.EW;
                    System.arraycopy(objArr2, i7, objArr2, i, this.NP - i);
                }
                this.EW[this.NP] = null;
            }
        }
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int EW = EW(obj);
        if (EW >= 0) {
            lc(EW);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            z |= remove(it2.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.NP - 1; i >= 0; i--) {
            if (!collection.contains(this.EW[i])) {
                lc(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.NP;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.NP;
        Object[] objArr = new Object[i];
        System.arraycopy(this.EW, 0, objArr, 0, i);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.NP * 14);
        sb.append('{');
        for (int i = 0; i < this.NP; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E NP = NP(i);
            if (NP != this) {
                sb.append(NP);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public EW(int i) {
        if (i == 0) {
            this.seu = lc;
            this.EW = Zd;
        } else {
            Zd(i);
        }
        this.NP = 0;
    }

    private Jjt<E, E> NP() {
        if (this.AJB == null) {
            this.AJB = new Jjt<E, E>() { // from class: com.bytedance.adsdk.NP.EW.1
                @Override // com.bytedance.adsdk.NP.Jjt
                public int EW() {
                    return EW.this.NP;
                }

                @Override // com.bytedance.adsdk.NP.Jjt
                public Map<E, E> NP() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // com.bytedance.adsdk.NP.Jjt
                public void lc() {
                    EW.this.clear();
                }

                @Override // com.bytedance.adsdk.NP.Jjt
                public Object EW(int i, int i2) {
                    return EW.this.EW[i];
                }

                @Override // com.bytedance.adsdk.NP.Jjt
                public int EW(Object obj) {
                    return EW.this.EW(obj);
                }

                @Override // com.bytedance.adsdk.NP.Jjt
                public void EW(int i) {
                    EW.this.lc(i);
                }
            };
        }
        return this.AJB;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.NP) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.NP));
        }
        System.arraycopy(this.EW, 0, tArr, 0, this.NP);
        int length = tArr.length;
        int i = this.NP;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    private int EW() {
        int i = this.NP;
        if (i == 0) {
            return -1;
        }
        int EW = NP.EW(this.seu, i, 0);
        if (EW >= 0 && this.EW[EW] != null) {
            int i2 = EW + 1;
            while (i2 < i && this.seu[i2] == 0) {
                if (this.EW[i2] == null) {
                    return i2;
                }
                i2++;
            }
            for (int i3 = EW - 1; i3 >= 0 && this.seu[i3] == 0; i3--) {
                if (this.EW[i3] == null) {
                    return i3;
                }
            }
            return ~i2;
        }
        return EW;
    }

    private static void EW(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (EW.class) {
                try {
                    if (dZO < 10) {
                        objArr[0] = oIF;
                        objArr[1] = iArr;
                        for (int i2 = i - 1; i2 >= 2; i2--) {
                            objArr[i2] = null;
                        }
                        oIF = objArr;
                        dZO++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (EW.class) {
                try {
                    if (bTk < 10) {
                        objArr[0] = oA;
                        objArr[1] = iArr;
                        for (int i3 = i - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        oA = objArr;
                        bTk++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void EW(int i) {
        int[] iArr = this.seu;
        if (iArr.length < i) {
            Object[] objArr = this.EW;
            Zd(i);
            int i2 = this.NP;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.seu, 0, i2);
                System.arraycopy(objArr, 0, this.EW, 0, this.NP);
            }
            EW(iArr, objArr, this.NP);
        }
    }

    public int EW(Object obj) {
        return obj == null ? EW() : EW(obj, obj.hashCode());
    }
}
