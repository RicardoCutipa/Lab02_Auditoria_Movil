package s4;

import java.io.Serializable;
import java.lang.Enum;
import r4.b;
import y4.f;
/* compiled from: EnumEntries.kt */
/* loaded from: classes.dex */
public final class a<T extends Enum<T>> extends b<T> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final T[] f4415a;

    public a(T[] tArr) {
        this.f4415a = tArr;
    }

    @Override // r4.a, java.util.Collection
    public final boolean contains(Object obj) {
        T t6;
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r52 = (Enum) obj;
        f.f(r52, "element");
        T[] tArr = this.f4415a;
        int ordinal = r52.ordinal();
        f.f(tArr, "<this>");
        if (ordinal >= 0 && ordinal <= tArr.length - 1) {
            t6 = tArr[ordinal];
        } else {
            t6 = null;
        }
        if (t6 != r52) {
            return false;
        }
        return true;
    }

    @Override // r4.b, java.util.List
    public final Object get(int i6) {
        T[] tArr = this.f4415a;
        int length = tArr.length;
        if (i6 >= 0 && i6 < length) {
            return tArr[i6];
        }
        throw new IndexOutOfBoundsException("index: " + i6 + ", size: " + length);
    }

    @Override // r4.a
    public final int h() {
        return this.f4415a.length;
    }

    @Override // r4.b, java.util.List
    public final int indexOf(Object obj) {
        T t6;
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r52 = (Enum) obj;
        f.f(r52, "element");
        int ordinal = r52.ordinal();
        T[] tArr = this.f4415a;
        f.f(tArr, "<this>");
        if (ordinal >= 0 && ordinal <= tArr.length - 1) {
            t6 = tArr[ordinal];
        } else {
            t6 = null;
        }
        if (t6 != r52) {
            return -1;
        }
        return ordinal;
    }

    @Override // r4.b, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r22 = (Enum) obj;
        f.f(r22, "element");
        return indexOf(r22);
    }
}
