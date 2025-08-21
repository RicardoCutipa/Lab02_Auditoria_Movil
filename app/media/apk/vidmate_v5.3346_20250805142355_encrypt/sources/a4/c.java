package a4;
/* compiled from: EmptyDisposable.java */
/* loaded from: classes.dex */
public enum c implements c4.b<Object> {
    INSTANCE,
    /* JADX INFO: Fake field, exist only in values array */
    NEVER;

    @Override // c4.f
    public final void clear() {
    }

    @Override // x3.b
    public final void g() {
    }

    @Override // c4.c
    public final int h() {
        return 2;
    }

    @Override // c4.f
    public final boolean isEmpty() {
        return true;
    }

    @Override // c4.f
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // c4.f
    public final Object poll() {
        return null;
    }
}
