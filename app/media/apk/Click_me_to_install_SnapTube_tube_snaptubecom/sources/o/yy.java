package o;

import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import java.util.List;
import o.ua4;
/* loaded from: classes2.dex */
public final class yy extends ua4 {
    public final long a;
    public final long b;
    public final ClientInfo c;
    public final Integer d;
    public final String e;
    public final List f;
    public final QosTier g;

    /* loaded from: classes2.dex */
    public static final class b extends ua4.a {
        public Long a;
        public Long b;
        public ClientInfo c;
        public Integer d;
        public String e;
        public List f;
        public QosTier g;

        @Override // o.ua4.a
        public ua4 a() {
            String str = "";
            if (this.a == null) {
                str = " requestTimeMs";
            }
            if (this.b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new yy(this.a.longValue(), this.b.longValue(), this.c, this.d, this.e, this.f, this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // o.ua4.a
        public ua4.a b(ClientInfo clientInfo) {
            this.c = clientInfo;
            return this;
        }

        @Override // o.ua4.a
        public ua4.a c(List list) {
            this.f = list;
            return this;
        }

        @Override // o.ua4.a
        public ua4.a d(Integer num) {
            this.d = num;
            return this;
        }

        @Override // o.ua4.a
        public ua4.a e(String str) {
            this.e = str;
            return this;
        }

        @Override // o.ua4.a
        public ua4.a f(QosTier qosTier) {
            this.g = qosTier;
            return this;
        }

        @Override // o.ua4.a
        public ua4.a g(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // o.ua4.a
        public ua4.a h(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    @Override // o.ua4
    public ClientInfo b() {
        return this.c;
    }

    @Override // o.ua4
    public List c() {
        return this.f;
    }

    @Override // o.ua4
    public Integer d() {
        return this.d;
    }

    @Override // o.ua4
    public String e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        ClientInfo clientInfo;
        Integer num;
        String str;
        List list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ua4)) {
            return false;
        }
        ua4 ua4Var = (ua4) obj;
        if (this.a == ua4Var.g() && this.b == ua4Var.h() && ((clientInfo = this.c) != null ? clientInfo.equals(ua4Var.b()) : ua4Var.b() == null) && ((num = this.d) != null ? num.equals(ua4Var.d()) : ua4Var.d() == null) && ((str = this.e) != null ? str.equals(ua4Var.e()) : ua4Var.e() == null) && ((list = this.f) != null ? list.equals(ua4Var.c()) : ua4Var.c() == null)) {
            QosTier qosTier = this.g;
            if (qosTier == null) {
                if (ua4Var.f() == null) {
                    return true;
                }
            } else if (qosTier.equals(ua4Var.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // o.ua4
    public QosTier f() {
        return this.g;
    }

    @Override // o.ua4
    public long g() {
        return this.a;
    }

    @Override // o.ua4
    public long h() {
        return this.b;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        long j = this.a;
        long j2 = this.b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        ClientInfo clientInfo = this.c;
        int i2 = 0;
        if (clientInfo == null) {
            hashCode = 0;
        } else {
            hashCode = clientInfo.hashCode();
        }
        int i3 = (i ^ hashCode) * 1000003;
        Integer num = this.d;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i4 = (i3 ^ hashCode2) * 1000003;
        String str = this.e;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i5 = (i4 ^ hashCode3) * 1000003;
        List list = this.f;
        if (list == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list.hashCode();
        }
        int i6 = (i5 ^ hashCode4) * 1000003;
        QosTier qosTier = this.g;
        if (qosTier != null) {
            i2 = qosTier.hashCode();
        }
        return i6 ^ i2;
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }

    public yy(long j, long j2, ClientInfo clientInfo, Integer num, String str, List list, QosTier qosTier) {
        this.a = j;
        this.b = j2;
        this.c = clientInfo;
        this.d = num;
        this.e = str;
        this.f = list;
        this.g = qosTier;
    }
}
