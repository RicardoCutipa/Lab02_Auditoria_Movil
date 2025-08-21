package o;

import java.util.AbstractList;
import java.util.List;
/* loaded from: classes5.dex */
public abstract class a1 extends AbstractList implements List, lx3 {
    public abstract int getSize();

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i) {
        return removeAt(i);
    }

    public abstract Object removeAt(int i);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }
}
