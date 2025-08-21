package o;

import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import java.util.Arrays;
import o.ka4;
/* loaded from: classes2.dex */
public final class xy extends ka4 {
    public final long a;
    public final Integer b;
    public final long c;
    public final byte[] d;
    public final String e;
    public final long f;
    public final NetworkConnectionInfo g;

    /* loaded from: classes2.dex */
    public static final class b extends ka4.a {
        public Long a;
        public Integer b;
        public Long c;
        public byte[] d;
        public String e;
        public Long f;
        public NetworkConnectionInfo g;

        @Override // o.ka4.a
        public ka4 a() {
            String str = "";
            if (this.a == null) {
                str = " eventTimeMs";
            }
            if (this.c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new xy(this.a.longValue(), this.b, this.c.longValue(), this.d, this.e, this.f.longValue(), this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // o.ka4.a
        public ka4.a b(Integer num) {
            this.b = num;
            return this;
        }

        @Override // o.ka4.a
        public ka4.a c(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // o.ka4.a
        public ka4.a d(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // o.ka4.a
        public ka4.a e(NetworkConnectionInfo networkConnectionInfo) {
            this.g = networkConnectionInfo;
            return this;
        }

        @Override // o.ka4.a
        public ka4.a f(byte[] bArr) {
            this.d = bArr;
            return this;
        }

        @Override // o.ka4.a
        public ka4.a g(String str) {
            this.e = str;
            return this;
        }

        @Override // o.ka4.a
        public ka4.a h(long j) {
            this.f = Long.valueOf(j);
            return this;
        }
    }

    @Override // o.ka4
    public Integer b() {
        return this.b;
    }

    @Override // o.ka4
    public long c() {
        return this.a;
    }

    @Override // o.ka4
    public long d() {
        return this.c;
    }

    @Override // o.ka4
    public NetworkConnectionInfo e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        Integer num;
        byte[] f;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ka4)) {
            return false;
        }
        ka4 ka4Var = (ka4) obj;
        if (this.a == ka4Var.c() && ((num = this.b) != null ? num.equals(ka4Var.b()) : ka4Var.b() == null) && this.c == ka4Var.d()) {
            byte[] bArr = this.d;
            if (ka4Var instanceof xy) {
                f = ((xy) ka4Var).d;
            } else {
                f = ka4Var.f();
            }
            if (Arrays.equals(bArr, f) && ((str = this.e) != null ? str.equals(ka4Var.g()) : ka4Var.g() == null) && this.f == ka4Var.h()) {
                NetworkConnectionInfo networkConnectionInfo = this.g;
                if (networkConnectionInfo == null) {
                    if (ka4Var.e() == null) {
                        return true;
                    }
                } else if (networkConnectionInfo.equals(ka4Var.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // o.ka4
    public byte[] f() {
        return this.d;
    }

    @Override // o.ka4
    public String g() {
        return this.e;
    }

    @Override // o.ka4
    public long h() {
        return this.f;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int i2 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        long j2 = this.c;
        int hashCode3 = (((((i ^ hashCode) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        long j3 = this.f;
        int i3 = (((hashCode3 ^ hashCode2) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.g;
        if (networkConnectionInfo != null) {
            i2 = networkConnectionInfo.hashCode();
        }
        return i3 ^ i2;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }

    public xy(long j, Integer num, long j2, byte[] bArr, String str, long j3, NetworkConnectionInfo networkConnectionInfo) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = networkConnectionInfo;
    }
}
