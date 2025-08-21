package q4;

import java.io.Serializable;
/* compiled from: LazyJVM.kt */
/* loaded from: classes.dex */
public final class f<T> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public x4.a<? extends T> f4125a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f4126b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f4127c;

    public f(x4.a aVar) {
        y4.f.f(aVar, "initializer");
        this.f4125a = aVar;
        this.f4126b = c1.a.f371t;
        this.f4127c = this;
    }

    public final T a() {
        T t6;
        T t7 = (T) this.f4126b;
        c1.a aVar = c1.a.f371t;
        if (t7 != aVar) {
            return t7;
        }
        synchronized (this.f4127c) {
            t6 = (T) this.f4126b;
            if (t6 == aVar) {
                x4.a<? extends T> aVar2 = this.f4125a;
                y4.f.c(aVar2);
                t6 = aVar2.invoke();
                this.f4126b = t6;
                this.f4125a = null;
            }
        }
        return t6;
    }

    public final String toString() {
        boolean z5;
        if (this.f4126b != c1.a.f371t) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            return String.valueOf(a());
        }
        return "Lazy value not initialized yet.";
    }
}
