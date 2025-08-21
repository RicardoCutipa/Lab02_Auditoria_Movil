package f4;
/* compiled from: ObservableFromArray.java */
/* loaded from: classes.dex */
public final class j<T> extends v3.d<T> {

    /* renamed from: a  reason: collision with root package name */
    public final T[] f1386a;

    /* compiled from: ObservableFromArray.java */
    /* loaded from: classes.dex */
    public static final class a<T> extends d4.c<T> {

        /* renamed from: a  reason: collision with root package name */
        public final v3.h<? super T> f1387a;

        /* renamed from: b  reason: collision with root package name */
        public final T[] f1388b;

        /* renamed from: c  reason: collision with root package name */
        public int f1389c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1390d;
        public volatile boolean e;

        public a(v3.h<? super T> hVar, T[] tArr) {
            this.f1387a = hVar;
            this.f1388b = tArr;
        }

        @Override // c4.f
        public final void clear() {
            this.f1389c = this.f1388b.length;
        }

        @Override // x3.b
        public final void g() {
            this.e = true;
        }

        @Override // c4.c
        public final int h() {
            this.f1390d = true;
            return 1;
        }

        @Override // c4.f
        public final boolean isEmpty() {
            if (this.f1389c == this.f1388b.length) {
                return true;
            }
            return false;
        }

        @Override // c4.f
        public final T poll() {
            int i6 = this.f1389c;
            T[] tArr = this.f1388b;
            if (i6 != tArr.length) {
                this.f1389c = i6 + 1;
                T t6 = tArr[i6];
                b4.b.b(t6, "The array element is null");
                return t6;
            }
            return null;
        }
    }

    public j(T[] tArr) {
        this.f1386a = tArr;
    }

    @Override // v3.d
    public final void h(v3.h<? super T> hVar) {
        T[] tArr = this.f1386a;
        a aVar = new a(hVar, tArr);
        hVar.c(aVar);
        if (aVar.f1390d) {
            return;
        }
        int length = tArr.length;
        for (int i6 = 0; i6 < length && !aVar.e; i6++) {
            T t6 = tArr[i6];
            if (t6 == null) {
                v3.h<? super T> hVar2 = aVar.f1387a;
                hVar2.a(new NullPointerException("The element at index " + i6 + " is null"));
                return;
            }
            aVar.f1387a.e(t6);
        }
        if (!aVar.e) {
            aVar.f1387a.b();
        }
    }
}
