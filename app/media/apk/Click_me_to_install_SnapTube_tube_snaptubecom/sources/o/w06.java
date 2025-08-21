package o;

import android.os.Bundle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes3.dex */
public final class w06 extends qp1 {
    public static final a e = new a(null);
    public static final List f = vu0.m("action_send", "clip");
    public final m45 d;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public w06(m45 m45Var) {
        cr3.f(m45Var, "newRewardStrategy");
        this.d = m45Var;
    }

    private final void p(Bundle bundle, int i, String str) {
        String str2;
        String str3;
        List list = f;
        String str4 = null;
        if (bundle != null) {
            str2 = cn0.j(bundle);
        } else {
            str2 = null;
        }
        if (!CollectionsKt___CollectionsKt.P(list, str2)) {
            return;
        }
        if (bundle != null) {
            str3 = cn0.j(bundle);
        } else {
            str3 = null;
        }
        String o2 = o(str3);
        if (bundle != null) {
            str4 = cn0.j(bundle);
        }
        k(o2, n(str4), i, str, qp1.a.a());
    }

    public static /* synthetic */ void q(w06 w06Var, Bundle bundle, int i, String str, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        w06Var.p(bundle, i, str);
    }

    @Override // o.qp1
    public int d(Bundle bundle) {
        String str;
        if (bundle != null) {
            str = cn0.j(bundle);
        } else {
            str = null;
        }
        return f(o(str), qp1.a.a());
    }

    @Override // o.qp1
    public String e(Bundle bundle) {
        String str;
        if (bundle != null) {
            str = cn0.j(bundle);
        } else {
            str = null;
        }
        return g(n(str));
    }

    @Override // o.qp1
    public void h(Bundle bundle) {
        q(this, bundle, -1, null, 4, null);
        this.d.h(bundle);
    }

    @Override // o.qp1
    public void i(Bundle bundle, long j) {
        this.d.i(bundle, j);
        p(bundle, qp1.a.b(), "free");
    }

    @Override // o.qp1
    public void j(Bundle bundle, int i) {
        this.d.j(bundle, i);
        p(bundle, i, "user_earned_reward");
    }

    public final String m(String... strArr) {
        String str = "key_download_available_times";
        for (String str2 : strArr) {
            if (str2 == null) {
                str2 = "default";
            }
            str = ((Object) str) + "_" + str2;
        }
        return str;
    }

    public final String n(String str) {
        String o2 = o(str);
        return o2 + "_download_count_from";
    }

    public final String o(String str) {
        if (z06.a(str)) {
            return m("action_send", "clip");
        }
        return m(str);
    }
}
