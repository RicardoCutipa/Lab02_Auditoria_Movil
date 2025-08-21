package o;

import androidx.fragment.app.FragmentActivity;
/* loaded from: classes4.dex */
public final class ht5 extends gt8 {
    public static final a b = new a(null);
    public final cz4 a = new cz4(0);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final ht5 a(FragmentActivity fragmentActivity) {
            cr3.f(fragmentActivity, "activity");
            return (ht5) new androidx.lifecycle.n(fragmentActivity).a(ht5.class);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final boolean s() {
        Integer num = (Integer) this.a.f();
        if (num == null) {
            num = 0;
        }
        if (num.intValue() <= 0) {
            return false;
        }
        return true;
    }
}
