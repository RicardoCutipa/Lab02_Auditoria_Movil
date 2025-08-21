package o;

import android.animation.AnimatorSet;
import android.content.Context;
/* loaded from: classes2.dex */
public final class ts0 {
    public static final a c = new a(null);
    public final Context a;
    public AnimatorSet b;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public ts0(Context context) {
        cr3.f(context, "context");
        this.a = context;
    }

    public final void a() {
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
