package g0;
/* compiled from: Preference.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public String f1434a;

    /* renamed from: b  reason: collision with root package name */
    public Long f1435b;

    public d(long j6, String str) {
        this.f1434a = str;
        this.f1435b = Long.valueOf(j6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.f1434a.equals(dVar.f1434a)) {
            return false;
        }
        Long l6 = this.f1435b;
        Long l7 = dVar.f1435b;
        if (l6 != null) {
            return l6.equals(l7);
        }
        if (l7 == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f1434a.hashCode() * 31;
        Long l6 = this.f1435b;
        if (l6 != null) {
            i6 = l6.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }
}
