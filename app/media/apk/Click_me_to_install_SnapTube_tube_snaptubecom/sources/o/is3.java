package o;

import java.util.List;
/* loaded from: classes.dex */
public final class is3 extends kotlin.collections.b {
    public final int a;
    public final int b;
    public final List c;

    public is3(int i, int i2, List list) {
        cr3.f(list, "items");
        this.a = i;
        this.b = i2;
        this.c = list;
    }

    @Override // kotlin.collections.b, java.util.List
    public Object get(int i) {
        if (i >= 0 && i < this.a) {
            return null;
        }
        int i2 = this.a;
        if (i < this.c.size() + i2 && i2 <= i) {
            return this.c.get(i - this.a);
        }
        int size = this.a + this.c.size();
        if (i < size() && size <= i) {
            return null;
        }
        throw new IndexOutOfBoundsException("Illegal attempt to access index " + i + " in ItemSnapshotList of size " + size());
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
        return this.a + this.c.size() + this.b;
    }
}
