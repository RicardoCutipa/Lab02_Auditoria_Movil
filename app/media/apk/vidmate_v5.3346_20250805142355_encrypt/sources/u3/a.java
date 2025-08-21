package u3;
/* compiled from: DoubleCheck.java */
/* loaded from: classes.dex */
public final class a<T> implements p4.a<T> {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f4526c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile p4.a<T> f4527a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f4528b = f4526c;

    public a(b bVar) {
        this.f4527a = bVar;
    }

    public static p4.a a(b bVar) {
        if (bVar instanceof a) {
            return bVar;
        }
        return new a(bVar);
    }

    public static void b(Object obj, Object obj2) {
        boolean z5;
        if (obj != f4526c) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 && obj != obj2) {
            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
        }
    }

    @Override // p4.a
    public final T get() {
        T t6 = (T) this.f4528b;
        Object obj = f4526c;
        if (t6 == obj) {
            synchronized (this) {
                t6 = this.f4528b;
                if (t6 == obj) {
                    t6 = this.f4527a.get();
                    b(this.f4528b, t6);
                    this.f4528b = t6;
                    this.f4527a = null;
                }
            }
        }
        return t6;
    }
}
