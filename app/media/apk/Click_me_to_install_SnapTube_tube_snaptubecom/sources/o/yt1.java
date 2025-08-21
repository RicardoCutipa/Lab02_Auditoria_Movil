package o;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public final class yt1 {
    public static final a c = new a(null);
    public ud1 a;
    public List b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final yt1 a() {
            return new yt1(null, new ArrayList());
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public yt1(ud1 ud1Var, List list) {
        cr3.f(list, "downloadedList");
        this.a = ud1Var;
        this.b = list;
    }

    public final ud1 a() {
        return this.a;
    }

    public final List b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yt1)) {
            return false;
        }
        yt1 yt1Var = (yt1) obj;
        if (cr3.a(this.a, yt1Var.a) && cr3.a(this.b, yt1Var.b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        ud1 ud1Var = this.a;
        if (ud1Var == null) {
            hashCode = 0;
        } else {
            hashCode = ud1Var.hashCode();
        }
        return (hashCode * 31) + this.b.hashCode();
    }

    public String toString() {
        ud1 ud1Var = this.a;
        List list = this.b;
        return "DownloadedPageList(dbPagerInfo=" + ud1Var + ", downloadedList=" + list + ")";
    }
}
