package a2;
/* compiled from: CycleDetector.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final Class<?> f121a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f122b;

    public m() {
        throw null;
    }

    public m(Class cls, boolean z5) {
        this.f121a = cls;
        this.f122b = z5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (!mVar.f121a.equals(this.f121a) || mVar.f122b != this.f122b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f121a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f122b).hashCode();
    }
}
