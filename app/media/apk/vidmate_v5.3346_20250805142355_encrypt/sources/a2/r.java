package a2;
/* compiled from: Lazy.java */
/* loaded from: classes.dex */
public final class r<T> implements l2.a<T> {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f130c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile Object f131a = f130c;

    /* renamed from: b  reason: collision with root package name */
    public volatile l2.a<T> f132b;

    public r(l2.a<T> aVar) {
        this.f132b = aVar;
    }

    @Override // l2.a
    public final T get() {
        T t6 = (T) this.f131a;
        Object obj = f130c;
        if (t6 == obj) {
            synchronized (this) {
                t6 = this.f131a;
                if (t6 == obj) {
                    t6 = this.f132b.get();
                    this.f131a = t6;
                    this.f132b = null;
                }
            }
        }
        return t6;
    }
}
