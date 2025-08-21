package p;
/* compiled from: EntityInsertionAdapter.java */
/* loaded from: classes.dex */
public abstract class b<T> extends m {
    public b(h hVar) {
        super(hVar);
    }

    public abstract void d(t.e eVar, T t6);

    public final void e(T t6) {
        t.e a6 = a();
        try {
            d(a6, t6);
            a6.f4437b.executeInsert();
        } finally {
            c(a6);
        }
    }
}
