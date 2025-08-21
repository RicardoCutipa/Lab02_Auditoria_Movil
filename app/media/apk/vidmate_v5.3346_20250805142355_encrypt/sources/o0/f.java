package o0;

import java.util.Arrays;
/* compiled from: EncodedPayload.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final l0.b f3272a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f3273b;

    public f(l0.b bVar, byte[] bArr) {
        if (bVar != null) {
            if (bArr != null) {
                this.f3272a = bVar;
                this.f3273b = bArr;
                return;
            }
            throw new NullPointerException("bytes is null");
        }
        throw new NullPointerException("encoding is null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (!this.f3272a.equals(fVar.f3272a)) {
            return false;
        }
        return Arrays.equals(this.f3273b, fVar.f3273b);
    }

    public final int hashCode() {
        return ((this.f3272a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f3273b);
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("EncodedPayload{encoding=");
        c6.append(this.f3272a);
        c6.append(", bytes=[...]}");
        return c6.toString();
    }
}
