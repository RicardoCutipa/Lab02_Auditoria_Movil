package o;

import java.util.Arrays;
/* loaded from: classes2.dex */
public final class e32 {
    public final k32 a;
    public final byte[] b;

    public e32(k32 k32Var, byte[] bArr) {
        if (k32Var != null) {
            if (bArr != null) {
                this.a = k32Var;
                this.b = bArr;
                return;
            }
            throw new NullPointerException("bytes is null");
        }
        throw new NullPointerException("encoding is null");
    }

    public byte[] a() {
        return this.b;
    }

    public k32 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e32)) {
            return false;
        }
        e32 e32Var = (e32) obj;
        if (!this.a.equals(e32Var.a)) {
            return false;
        }
        return Arrays.equals(this.b, e32Var.b);
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
