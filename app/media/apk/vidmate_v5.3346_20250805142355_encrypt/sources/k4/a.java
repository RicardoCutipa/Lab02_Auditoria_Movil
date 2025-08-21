package k4;
/* compiled from: AppendOnlyLinkedArrayList.java */
/* loaded from: classes.dex */
public final class a<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f2168a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f2169b;

    /* renamed from: c  reason: collision with root package name */
    public int f2170c;

    /* compiled from: AppendOnlyLinkedArrayList.java */
    /* renamed from: k4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0034a<T> extends z3.e<T> {
        @Override // z3.e
        boolean test(T t6);
    }

    public a() {
        Object[] objArr = new Object[5];
        this.f2168a = objArr;
        this.f2169b = objArr;
    }

    public final void a(T t6) {
        int i6 = this.f2170c;
        if (i6 == 4) {
            Object[] objArr = new Object[5];
            this.f2169b[4] = objArr;
            this.f2169b = objArr;
            i6 = 0;
        }
        this.f2169b[i6] = t6;
        this.f2170c = i6 + 1;
    }

    public final void b(InterfaceC0034a<? super T> interfaceC0034a) {
        Object obj;
        for (Object[] objArr = this.f2168a; objArr != null; objArr = objArr[4]) {
            for (int i6 = 0; i6 < 4 && (obj = objArr[i6]) != null; i6++) {
                if (interfaceC0034a.test(obj)) {
                    return;
                }
            }
        }
    }
}
