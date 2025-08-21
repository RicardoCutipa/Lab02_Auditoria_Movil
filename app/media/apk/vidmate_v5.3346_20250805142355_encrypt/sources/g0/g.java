package g0;
/* compiled from: SystemIdInfo.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final String f1438a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1439b;

    public g(String str, int i6) {
        this.f1438a = str;
        this.f1439b = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f1439b != gVar.f1439b) {
            return false;
        }
        return this.f1438a.equals(gVar.f1438a);
    }

    public final int hashCode() {
        return (this.f1438a.hashCode() * 31) + this.f1439b;
    }
}
