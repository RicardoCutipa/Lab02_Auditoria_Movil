package o;

import com.snaptube.premium.movie.datasource.Status;
/* loaded from: classes4.dex */
public final class s35 {
    public static final a c = new a(null);
    public static final s35 d = new s35(Status.INIT, null, 2, null);
    public static final s35 e = new s35(Status.SUCCESS, null, 2, null);
    public static final s35 f = new s35(Status.RUNNING, null, 2, null);
    public final Status a;
    public final String b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final s35 a() {
            return s35.e;
        }

        public final s35 b() {
            return s35.f;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public s35(Status status, String str) {
        this.a = status;
        this.b = str;
    }

    public final Status c() {
        return this.a;
    }

    public final boolean d(s35 s35Var) {
        String str;
        if (equals(s35Var)) {
            String str2 = this.b;
            if (s35Var != null) {
                str = s35Var.b;
            } else {
                str = null;
            }
            if (cr3.a(str2, str)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof s35) && this.a == ((s35) obj).a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        String str = this.b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        Status status = this.a;
        String str = this.b;
        return "NetworkState(status=" + status + ", msg=" + str + ")";
    }

    public /* synthetic */ s35(Status status, String str, int i, nf1 nf1Var) {
        this(status, (i & 2) != 0 ? null : str);
    }
}
