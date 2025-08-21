package o;

import com.google.android.datatransport.Priority;
import java.util.Arrays;
import o.p88;
/* loaded from: classes2.dex */
public final class gz extends p88 {
    public final String a;
    public final byte[] b;
    public final Priority c;

    /* loaded from: classes2.dex */
    public static final class b extends p88.a {
        public String a;
        public byte[] b;
        public Priority c;

        @Override // o.p88.a
        public p88 a() {
            String str = "";
            if (this.a == null) {
                str = " backendName";
            }
            if (this.c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new gz(this.a, this.b, this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // o.p88.a
        public p88.a b(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            throw new NullPointerException("Null backendName");
        }

        @Override // o.p88.a
        public p88.a c(byte[] bArr) {
            this.b = bArr;
            return this;
        }

        @Override // o.p88.a
        public p88.a d(Priority priority) {
            if (priority != null) {
                this.c = priority;
                return this;
            }
            throw new NullPointerException("Null priority");
        }
    }

    @Override // o.p88
    public String b() {
        return this.a;
    }

    @Override // o.p88
    public byte[] c() {
        return this.b;
    }

    @Override // o.p88
    public Priority d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        byte[] c;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p88)) {
            return false;
        }
        p88 p88Var = (p88) obj;
        if (this.a.equals(p88Var.b())) {
            byte[] bArr = this.b;
            if (p88Var instanceof gz) {
                c = ((gz) p88Var).b;
            } else {
                c = p88Var.c();
            }
            if (Arrays.equals(bArr, c) && this.c.equals(p88Var.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }

    public gz(String str, byte[] bArr, Priority priority) {
        this.a = str;
        this.b = bArr;
        this.c = priority;
    }
}
