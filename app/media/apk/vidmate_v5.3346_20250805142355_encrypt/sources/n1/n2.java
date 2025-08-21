package n1;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class n2 implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public int f2965a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final int f2966b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ o2 f2967c;

    public n2(o2 o2Var) {
        this.f2967c = o2Var;
        this.f2966b = o2Var.n();
    }

    @Override // java.util.Iterator
    /* renamed from: a */
    public final Object next() {
        int i6 = this.f2965a;
        if (i6 < this.f2966b) {
            this.f2965a = i6 + 1;
            return Byte.valueOf(this.f2967c.o(i6));
        }
        throw new NoSuchElementException();
    }

    public final void b() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2965a < this.f2966b) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void remove() {
        b();
        throw null;
    }
}
