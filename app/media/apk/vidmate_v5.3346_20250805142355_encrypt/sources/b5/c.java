package b5;
/* compiled from: PrimitiveRanges.kt */
/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: d  reason: collision with root package name */
    public static final c f340d = new c(1, 0);

    public c(int i6, int i7) {
        super(i6, i7, 1);
    }

    @Override // b5.a
    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (this.f333a != cVar.f333a || this.f334b != cVar.f334b) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // b5.a
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f333a * 31) + this.f334b;
    }

    @Override // b5.a
    public final boolean isEmpty() {
        if (this.f333a > this.f334b) {
            return true;
        }
        return false;
    }

    @Override // b5.a
    public final String toString() {
        return this.f333a + ".." + this.f334b;
    }
}
