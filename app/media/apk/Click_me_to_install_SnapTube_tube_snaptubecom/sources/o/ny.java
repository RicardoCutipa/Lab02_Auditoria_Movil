package o;

import java.util.Arrays;
import o.qz;
/* loaded from: classes2.dex */
public final class ny extends qz {
    public final Iterable a;
    public final byte[] b;

    /* loaded from: classes2.dex */
    public static final class b extends qz.a {
        public Iterable a;
        public byte[] b;

        @Override // o.qz.a
        public qz a() {
            String str = "";
            if (this.a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new ny(this.a, this.b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // o.qz.a
        public qz.a b(Iterable iterable) {
            if (iterable != null) {
                this.a = iterable;
                return this;
            }
            throw new NullPointerException("Null events");
        }

        @Override // o.qz.a
        public qz.a c(byte[] bArr) {
            this.b = bArr;
            return this;
        }
    }

    @Override // o.qz
    public Iterable b() {
        return this.a;
    }

    @Override // o.qz
    public byte[] c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        byte[] c;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qz)) {
            return false;
        }
        qz qzVar = (qz) obj;
        if (this.a.equals(qzVar.b())) {
            byte[] bArr = this.b;
            if (qzVar instanceof ny) {
                c = ((ny) qzVar).b;
            } else {
                c = qzVar.c();
            }
            if (Arrays.equals(bArr, c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.a + ", extras=" + Arrays.toString(this.b) + "}";
    }

    public ny(Iterable iterable, byte[] bArr) {
        this.a = iterable;
        this.b = bArr;
    }
}
