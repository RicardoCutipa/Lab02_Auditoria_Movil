package o;

import android.content.Intent;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
/* loaded from: classes2.dex */
public final class is0 {
    public static final a a = new a(null);

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final Intent a(String str) {
            cr3.f(str, "from");
            Intent intent = new Intent("phoenix.intent.action.OUTER_CLEAN");
            intent.putExtra("clean_from", str);
            intent.putExtra("fragment_name", CleanBaseActivity.d);
            return intent;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
