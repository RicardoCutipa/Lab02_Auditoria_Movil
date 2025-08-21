package b4;
/* compiled from: Functions.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final c f328a = new c();

    /* renamed from: b  reason: collision with root package name */
    public static final C0008a f329b = new C0008a();

    /* renamed from: c  reason: collision with root package name */
    public static final b f330c = new b();

    /* renamed from: d  reason: collision with root package name */
    public static final d f331d = new d();
    public static final e e = new e();

    /* compiled from: Functions.java */
    /* renamed from: b4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0008a implements z3.a {
        @Override // z3.a
        public final void run() {
        }

        public final String toString() {
            return "EmptyAction";
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes.dex */
    public static final class b implements z3.c<Object> {
        @Override // z3.c
        public final void accept(Object obj) {
        }

        public final String toString() {
            return "EmptyConsumer";
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes.dex */
    public static final class c implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
        }

        public final String toString() {
            return "EmptyRunnable";
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes.dex */
    public static final class d implements z3.c<Throwable> {
        @Override // z3.c
        public final void accept(Throwable th) {
            m4.a.b(new y3.b(th));
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes.dex */
    public static final class e implements z3.e<Object> {
        @Override // z3.e
        public final boolean test(Object obj) {
            return true;
        }
    }
}
