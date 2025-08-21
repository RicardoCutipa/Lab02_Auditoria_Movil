package o;

import android.os.Bundle;
/* loaded from: classes3.dex */
public final class j80 extends qp1 {
    public static final a e = new a(null);
    public final m45 d;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public j80(m45 m45Var) {
        cr3.f(m45Var, "newRewardStrategy");
        this.d = m45Var;
    }

    public static /* synthetic */ void n(j80 j80Var, Bundle bundle, int i, String str, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        j80Var.m(bundle, i, str);
    }

    @Override // o.qp1
    public int d(Bundle bundle) {
        return f("key_download_available_times_batch_download", qp1.a.a());
    }

    @Override // o.qp1
    public String e(Bundle bundle) {
        return g("key_download_available_times_batch_download_download_count_from");
    }

    @Override // o.qp1
    public void h(Bundle bundle) {
        this.d.h(bundle);
        n(this, bundle, -1, null, 4, null);
    }

    @Override // o.qp1
    public void i(Bundle bundle, long j) {
        this.d.i(bundle, j);
        m(bundle, qp1.a.b(), "free");
    }

    @Override // o.qp1
    public void j(Bundle bundle, int i) {
        this.d.j(bundle, i);
        m(bundle, i, "user_earned_reward");
    }

    public final void m(Bundle bundle, int i, String str) {
        k("key_download_available_times_batch_download", "key_download_available_times_batch_download_download_count_from", i, str, qp1.a.a());
    }
}
