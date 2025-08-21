package com.snaptube.extractor.pluginlib.sites.youtube.jsextractor;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import o.ty3;
/* loaded from: classes3.dex */
public class ObjToIntMap implements Serializable {
    private static final int A = -1640531527;
    private static final Object DELETED = new Object();
    private static final boolean check = false;
    private static final long serialVersionUID = -1542220580748809402L;
    private int keyCount;
    private transient Object[] keys;
    private transient int occupiedCount;
    private int power;
    private transient int[] values;

    /* loaded from: classes3.dex */
    public static class a {
        public ObjToIntMap a;
        public int b;
        public int c;
        public Object[] d;
        public int[] e;

        public a(ObjToIntMap objToIntMap) {
            this.a = objToIntMap;
        }

        public final void a(Object[] objArr, int[] iArr, int i) {
            this.d = objArr;
            this.e = iArr;
            this.b = -1;
            this.c = i;
        }
    }

    public ObjToIntMap() {
        this(4);
    }

    public static int e(int i, int i2, int i3) {
        int i4 = 32 - (i3 * 2);
        if (i4 >= 0) {
            i >>>= i4;
        } else {
            i2 >>>= -i4;
        }
        return (i & i2) | 1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        int i = this.keyCount;
        if (i != 0) {
            this.keyCount = 0;
            int i2 = 1 << this.power;
            this.keys = new Object[i2];
            this.values = new int[i2 * 2];
            for (int i3 = 0; i3 != i; i3++) {
                Object readObject = objectInputStream.readObject();
                this.values[c(readObject, readObject.hashCode())] = objectInputStream.readInt();
            }
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        int i = this.keyCount;
        int i2 = 0;
        while (i != 0) {
            Object obj = this.keys[i2];
            if (obj != null && obj != DELETED) {
                i--;
                objectOutputStream.writeObject(obj);
                objectOutputStream.writeInt(this.values[i2]);
            }
            i2++;
        }
    }

    public final int a(Object obj) {
        int i;
        int hashCode = obj.hashCode();
        Object[] objArr = this.keys;
        int i2 = -1;
        if (objArr != null) {
            int i3 = A * hashCode;
            int i4 = this.power;
            i = i3 >>> (32 - i4);
            Object obj2 = objArr[i];
            if (obj2 != null) {
                int i5 = 1 << i4;
                if (obj2 != obj && (this.values[i5 + i] != hashCode || !obj2.equals(obj))) {
                    if (obj2 == DELETED) {
                        i2 = i;
                    }
                    int i6 = i5 - 1;
                    int e = e(i3, i6, this.power);
                    while (true) {
                        i = (i + e) & i6;
                        Object obj3 = this.keys[i];
                        if (obj3 != null) {
                            if (obj3 == obj || (this.values[i5 + i] == hashCode && obj3.equals(obj))) {
                                break;
                            } else if (obj3 == DELETED && i2 < 0) {
                                i2 = i;
                            }
                        } else {
                            break;
                        }
                    }
                }
                return i;
            }
        } else {
            i = -1;
        }
        if (i2 < 0) {
            if (this.keys != null) {
                int i7 = this.occupiedCount;
                if (i7 * 4 < (1 << this.power) * 3) {
                    this.occupiedCount = i7 + 1;
                    i2 = i;
                }
            }
            d();
            return c(obj, hashCode);
        }
        this.keys[i2] = obj;
        this.values[(1 << this.power) + i2] = hashCode;
        this.keyCount++;
        return i2;
    }

    public final int b(Object obj) {
        if (this.keys != null) {
            int hashCode = obj.hashCode();
            int i = A * hashCode;
            int i2 = this.power;
            int i3 = i >>> (32 - i2);
            Object obj2 = this.keys[i3];
            if (obj2 != null) {
                int i4 = 1 << i2;
                if (obj2 != obj && (this.values[i4 + i3] != hashCode || !obj2.equals(obj))) {
                    int i5 = i4 - 1;
                    int e = e(i, i5, this.power);
                    while (true) {
                        i3 = (i3 + e) & i5;
                        Object obj3 = this.keys[i3];
                        if (obj3 != null) {
                            if (obj3 == obj || (this.values[i4 + i3] == hashCode && obj3.equals(obj))) {
                                break;
                            }
                        } else {
                            return -1;
                        }
                    }
                }
                return i3;
            }
            return -1;
        }
        return -1;
    }

    public final int c(Object obj, int i) {
        int i2 = A * i;
        int i3 = this.power;
        int i4 = i2 >>> (32 - i3);
        int i5 = 1 << i3;
        if (this.keys[i4] != null) {
            int i6 = i5 - 1;
            int e = e(i2, i6, i3);
            do {
                i4 = (i4 + e) & i6;
            } while (this.keys[i4] != null);
            this.keys[i4] = obj;
            this.values[i5 + i4] = i;
            this.occupiedCount++;
            this.keyCount++;
            return i4;
        }
        this.keys[i4] = obj;
        this.values[i5 + i4] = i;
        this.occupiedCount++;
        this.keyCount++;
        return i4;
    }

    public void clear() {
        int length = this.keys.length;
        while (length != 0) {
            length--;
            this.keys[length] = null;
        }
        this.keyCount = 0;
        this.occupiedCount = 0;
    }

    public final void d() {
        Object[] objArr = this.keys;
        if (objArr == null) {
            int i = 1 << this.power;
            this.keys = new Object[i];
            this.values = new int[i * 2];
            return;
        }
        int i2 = this.keyCount;
        if (i2 * 2 >= this.occupiedCount) {
            this.power++;
        }
        int i3 = 1 << this.power;
        int[] iArr = this.values;
        int length = objArr.length;
        this.keys = new Object[i3];
        this.values = new int[i3 * 2];
        int i4 = 0;
        this.keyCount = 0;
        this.occupiedCount = 0;
        while (i2 != 0) {
            Object obj = objArr[i4];
            if (obj != null && obj != DELETED) {
                this.values[c(obj, iArr[length + i4])] = iArr[i4];
                i2--;
            }
            i4++;
        }
    }

    public int get(Object obj, int i) {
        if (obj == null) {
            obj = UniqueTag.NULL_VALUE;
        }
        int b = b(obj);
        if (b >= 0) {
            return this.values[b];
        }
        return i;
    }

    public int getExisting(Object obj) {
        if (obj == null) {
            obj = UniqueTag.NULL_VALUE;
        }
        int b = b(obj);
        if (b >= 0) {
            return this.values[b];
        }
        ty3.a();
        return 0;
    }

    public Object[] getKeys() {
        Object[] objArr = new Object[this.keyCount];
        getKeys(objArr, 0);
        return objArr;
    }

    public boolean has(Object obj) {
        if (obj == null) {
            obj = UniqueTag.NULL_VALUE;
        }
        if (b(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final void initIterator(a aVar) {
        aVar.a(this.keys, this.values, this.keyCount);
    }

    public Object intern(Object obj) {
        boolean z;
        if (obj == null) {
            obj = UniqueTag.NULL_VALUE;
            z = true;
        } else {
            z = false;
        }
        int a2 = a(obj);
        this.values[a2] = 0;
        if (z) {
            return null;
        }
        return this.keys[a2];
    }

    public boolean isEmpty() {
        if (this.keyCount == 0) {
            return true;
        }
        return false;
    }

    public a newIterator() {
        return new a(this);
    }

    public void put(Object obj, int i) {
        if (obj == null) {
            obj = UniqueTag.NULL_VALUE;
        }
        this.values[a(obj)] = i;
    }

    public void remove(Object obj) {
        if (obj == null) {
            obj = UniqueTag.NULL_VALUE;
        }
        int b = b(obj);
        if (b >= 0) {
            this.keys[b] = DELETED;
            this.keyCount--;
        }
    }

    public int size() {
        return this.keyCount;
    }

    public ObjToIntMap(int i) {
        if (i < 0) {
            ty3.a();
        }
        int i2 = 2;
        while ((1 << i2) < (i * 4) / 3) {
            i2++;
        }
        this.power = i2;
    }

    public void getKeys(Object[] objArr, int i) {
        int i2 = this.keyCount;
        int i3 = 0;
        while (i2 != 0) {
            Object obj = this.keys[i3];
            if (obj != null && obj != DELETED) {
                if (obj == UniqueTag.NULL_VALUE) {
                    obj = null;
                }
                objArr[i] = obj;
                i++;
                i2--;
            }
            i3++;
        }
    }
}
