package p0;

import java.util.Arrays;
/* compiled from: AutoValue_BackendRequest.java */
/* loaded from: classes.dex */
public final class a extends f {

    /* renamed from: a  reason: collision with root package name */
    public final Iterable<o0.g> f3402a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f3403b;

    public a() {
        throw null;
    }

    public a(Iterable iterable, byte[] bArr) {
        this.f3402a = iterable;
        this.f3403b = bArr;
    }

    @Override // p0.f
    public final Iterable<o0.g> a() {
        return this.f3402a;
    }

    @Override // p0.f
    public final byte[] b() {
        return this.f3403b;
    }

    public final boolean equals(Object obj) {
        byte[] b6;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f3402a.equals(fVar.a())) {
            byte[] bArr = this.f3403b;
            if (fVar instanceof a) {
                b6 = ((a) fVar).f3403b;
            } else {
                b6 = fVar.b();
            }
            if (Arrays.equals(bArr, b6)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f3402a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f3403b);
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("BackendRequest{events=");
        c6.append(this.f3402a);
        c6.append(", extras=");
        c6.append(Arrays.toString(this.f3403b));
        c6.append("}");
        return c6.toString();
    }
}
