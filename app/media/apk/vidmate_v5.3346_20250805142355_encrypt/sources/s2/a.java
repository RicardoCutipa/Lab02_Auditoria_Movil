package s2;

import javax.annotation.Nonnull;
/* compiled from: AutoValue_LibraryVersion.java */
/* loaded from: classes.dex */
public final class a extends d {

    /* renamed from: a  reason: collision with root package name */
    public final String f4399a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4400b;

    public a(String str, String str2) {
        if (str != null) {
            this.f4399a = str;
            if (str2 != null) {
                this.f4400b = str2;
                return;
            }
            throw new NullPointerException("Null version");
        }
        throw new NullPointerException("Null libraryName");
    }

    @Override // s2.d
    @Nonnull
    public final String a() {
        return this.f4399a;
    }

    @Override // s2.d
    @Nonnull
    public final String b() {
        return this.f4400b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f4399a.equals(dVar.a()) && this.f4400b.equals(dVar.b())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f4399a.hashCode() ^ 1000003) * 1000003) ^ this.f4400b.hashCode();
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("LibraryVersion{libraryName=");
        c6.append(this.f4399a);
        c6.append(", version=");
        return k3.e.f(c6, this.f4400b, "}");
    }
}
