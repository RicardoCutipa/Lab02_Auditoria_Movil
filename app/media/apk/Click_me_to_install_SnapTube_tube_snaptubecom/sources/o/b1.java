package o;

import java.util.AbstractSet;
import java.util.Set;
/* loaded from: classes5.dex */
public abstract class b1 extends AbstractSet implements Set, qx3 {
    public abstract int getSize();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return getSize();
    }
}
