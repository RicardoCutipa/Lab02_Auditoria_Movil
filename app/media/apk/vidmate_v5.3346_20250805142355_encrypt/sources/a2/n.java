package a2;
/* compiled from: Dependency.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final Class<?> f123a;

    /* renamed from: b  reason: collision with root package name */
    public final int f124b;

    /* renamed from: c  reason: collision with root package name */
    public final int f125c;

    public n(Class<?> cls, int i6, int i7) {
        this.f123a = cls;
        this.f124b = i6;
        this.f125c = i7;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f123a != nVar.f123a || this.f124b != nVar.f124b || this.f125c != nVar.f125c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.f123a.hashCode() ^ 1000003) * 1000003) ^ this.f124b) * 1000003) ^ this.f125c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f123a);
        sb.append(", type=");
        int i6 = this.f124b;
        boolean z5 = true;
        if (i6 == 1) {
            str = "required";
        } else if (i6 == 0) {
            str = "optional";
        } else {
            str = "set";
        }
        sb.append(str);
        sb.append(", direct=");
        if (this.f125c != 0) {
            z5 = false;
        }
        sb.append(z5);
        sb.append("}");
        return sb.toString();
    }
}
